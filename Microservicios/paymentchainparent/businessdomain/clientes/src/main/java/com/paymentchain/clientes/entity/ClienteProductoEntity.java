package com.paymentchain.clientes.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ClienteProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private long productoId;

    @Transient
    private String productoName;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, targetEntity = ClienteEntity.class)
    @JoinColumn(name = "clienteId", nullable = true)
    private ClienteEntity cliente;
}
