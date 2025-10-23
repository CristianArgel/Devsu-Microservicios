/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 *
 * @author cristian.argel
 */
@Entity
@Table(name = "cuenta")
@Getter
@Setter
@NoArgsConstructor
public class Cuenta {
    @Id
    @Column(name = "numero_cuenta")
    private String numeroCuenta;
    @Column(nullable = false)
    private String tipo; // Ahorros | Corriente
    @Column(name = "saldo", nullable = false)
    private BigDecimal saldo;
    @Column(nullable = false)
    private boolean estado = true;
    @Column(name = "cliente_id", nullable = false)
    private String clienteId;

}
