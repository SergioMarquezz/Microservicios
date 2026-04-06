/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Controller.java to edit this template
 */
package com.paymentchain.clientes.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.paymentchain.clientes.entity.ClienteEntity;
import com.paymentchain.clientes.entity.ClienteProductoEntity;
import com.paymentchain.clientes.repository.ClienteRepository;


import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.ChannelOption;
import io.netty.handler.codec.quic.EpollQuicUtils;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;



/**
 *
 * @author 1018949
 */
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteRepository repositoryCliente;
    private final WebClient productsWebClientBuilder;
    private final WebClient transactionsWebClientBuilder;

    @Autowired
    private Environment environment;


    public ClienteController(@Qualifier("productsWebClient") WebClient productsWebClientBuilder, @Qualifier("transactionsWebClient") WebClient transactionsWebClientBuilder) {
        this.productsWebClientBuilder = productsWebClientBuilder;
        this.transactionsWebClientBuilder = transactionsWebClientBuilder;
    }

    @GetMapping("/ambiente")
    public String checkAmbiente(){
        String ambiente = environment.getProperty("cliente.perfil.activo");

        return "El microservicio esta levantado en el ambiente "+ambiente;
    }
    
    @GetMapping()
    public List<ClienteEntity> getClientes(){
        return repositoryCliente.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCliente(@PathVariable long id) {
        
        Optional<ClienteEntity> optionalCliente = repositoryCliente.findById(id);
        if(optionalCliente.isPresent()){
         
            return new ResponseEntity<>(optionalCliente.get(), HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCliente(@PathVariable long id, @RequestBody ClienteEntity customer) {
        
        Optional<ClienteEntity> optionalCliente = repositoryCliente.findById(id);
        if(optionalCliente.isPresent()){
            ClienteEntity clienteNuevo = optionalCliente.get();
            clienteNuevo.setName(customer.getName());
            clienteNuevo.setPhone(customer.getPhone());
            
            ClienteEntity actualizarCliente = repositoryCliente.save(clienteNuevo);
            return new ResponseEntity<>(actualizarCliente, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping
    public ResponseEntity<?> guardarCliente(@RequestBody ClienteEntity cliente){
        cliente.getProductos().forEach(producto -> producto.setCliente(cliente));
        ClienteEntity guardarCliente = repositoryCliente.save(cliente);
        return ResponseEntity.ok(guardarCliente);

    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCliente(@PathVariable long id){
       repositoryCliente.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
              
    }

    @GetMapping("/full")
    public ClienteEntity getClienteByCode(@RequestParam("code") String code) {
        ClienteEntity clienteEntity = repositoryCliente.findByCode(code);

        List<ClienteProductoEntity> clienteProductos = clienteEntity.getProductos();
        clienteProductos.forEach(productos -> {
            String productoNombre = getProductoNombre(productos.getId());
            productos.setProductoName(productoNombre);

        });
        List<?> transactions = getTransactions(clienteEntity.getNumeroCuenta());
        clienteEntity.setTransactions(transactions);
        return clienteEntity;
    }

    private String getProductoNombre(long id){

        return productsWebClientBuilder.get()
                .uri("/"+ id)
                .retrieve()
                .bodyToMono(Map.class)
                .map(productos -> productos.get("name").toString())
                .block();
    }

    private List<?> getTransactions(String cuentaNumero){

        return transactionsWebClientBuilder.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/clientes/transacciones")
                        .queryParam("ibanAccount", cuentaNumero)
                        .build())
                .retrieve()
                .bodyToFlux(Object.class)
                .collectList()
                .block();
    }
    
}
