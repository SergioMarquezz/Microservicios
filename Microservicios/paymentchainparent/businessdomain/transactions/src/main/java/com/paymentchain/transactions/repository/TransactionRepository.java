package com.paymentchain.transactions.repository;

import com.paymentchain.transactions.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    @Query("SELECT t FROM TransactionEntity t WHERE t.ibanAccount = ?1")
    public List<TransactionEntity> findByIbanAccount(String ibanAccount);
}
