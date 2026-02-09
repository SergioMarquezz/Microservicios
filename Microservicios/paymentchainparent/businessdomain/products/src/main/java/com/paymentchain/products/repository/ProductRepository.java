/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package com.paymentchain.products.repository;

import com.paymentchain.products.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author 1018949
 */
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {


}
