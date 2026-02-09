/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package com.paymentchain.clientes.repository;

import com.paymentchain.clientes.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 *
 * @author 1018949
 */
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    @Query("SELECT c FROM  ClienteEntity c WHERE c.code = ?1")
    ClienteEntity findByCode(String code);

    @Query("SELECT c FROM  ClienteEntity c WHERE c.numeroCuenta = ?1")
    ClienteEntity findByCuenta(String cuenta);
}
