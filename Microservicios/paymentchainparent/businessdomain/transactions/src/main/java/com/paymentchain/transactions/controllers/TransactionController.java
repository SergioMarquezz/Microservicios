package com.paymentchain.transactions.controllers;

import com.paymentchain.transactions.entity.TransactionEntity;
import com.paymentchain.transactions.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transacciones")
public class TransactionController {

    @Autowired
    TransactionRepository transactionRepository;

    @GetMapping()
    public List<TransactionEntity> list() {
        return transactionRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionEntity> get(@PathVariable long id) {
      // return transactionRepository.findById(id).map(x -> ResponseEntity.ok(x)).orElse(ResponseEntity.notFound().build());
        return transactionRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/clientes/transacciones")
    public List<TransactionEntity> get(@RequestParam(name = "ibanAccount") String ibanAccount) {
        return transactionRepository.findByIbanAccount(ibanAccount);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable long id, @RequestBody TransactionEntity input) {
        TransactionEntity txs = transactionRepository.findById(id).get();
        txs.setAmount(input.getAmount());
        txs.setChannel(input.getChannel());
        txs.setDate(input.getDate());
        txs.setDescription(input.getDescription());
        txs.setFee(input.getFee());
        txs.setIbanAccount(input.getIbanAccount());
        txs.setReference(input.getReference());
        txs.setStatus(input.getStatus());
        TransactionEntity save = transactionRepository.save(txs);
        return ResponseEntity.ok(save);
    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody TransactionEntity input) {
        TransactionEntity save = transactionRepository.save(input);
        return ResponseEntity.ok(save);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id) {
        Optional<TransactionEntity> findById = transactionRepository.findById(id);
        if(findById.get() != null){
            transactionRepository.delete(findById.get());
        }
        return ResponseEntity.ok().build();
    }

}
