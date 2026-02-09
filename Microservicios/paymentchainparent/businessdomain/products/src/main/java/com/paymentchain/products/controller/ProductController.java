/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Controller.java to edit this template
 */
package com.paymentchain.products.controller;

import com.paymentchain.products.entity.ProductEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.paymentchain.products.repository.ProductRepository;

/**
 *
 * @author 1018949
 */
@RestController
@RequestMapping("/products")
public class ProductController {
    
    @Autowired
    private ProductRepository repositoryProducto;
    
    @GetMapping()
    public List<ProductEntity> getProductos(){
        return repositoryProducto.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getProducto(@PathVariable("id") long id) {
        
        Optional<ProductEntity> optionalProducto = repositoryProducto.findById(id);
        if(optionalProducto.isPresent()){
         
            return new ResponseEntity<>(optionalProducto.get(), HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProducto(@PathVariable long id, @RequestBody ProductEntity producto) {
        
        Optional<ProductEntity> optionalProducto = repositoryProducto.findById(id);
        if(optionalProducto.isPresent()){
            ProductEntity productoNuevo = optionalProducto.get();
            productoNuevo.setName(producto.getName());
            productoNuevo.setCode(producto.getCode());
            
            ProductEntity actualizarCliente = repositoryProducto.save(productoNuevo);
            return new ResponseEntity<>(actualizarCliente, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping
    public ResponseEntity<?> guardarProducto(@RequestBody ProductEntity producto){
        ProductEntity guardarProducto = repositoryProducto.save(producto);
        return ResponseEntity.ok(guardarProducto);
              
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable long id){
       repositoryProducto.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
              
    }
    
}
