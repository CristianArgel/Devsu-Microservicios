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
import java.time.Instant;
import java.util.UUID;

/**
 *
 * @author cristian.argel
 */
@Entity
@Table(name = "movimiento")
@Getter
@Setter
@NoArgsConstructor
public class Movimiento {

    @Id
    private UUID id = UUID.randomUUID();
    @Column(nullable = false)
    private Instant fecha;
    @Column(name = "numero_cuenta", nullable = false)
    private String numeroCuenta;
    @Column(nullable = false)
    private String tipo; // Deposito o Retiro
    @Column(nullable = false)
    private BigDecimal valor; // positivo para depósito, negativo para retiro
    @Column(name = "saldo_resultante", nullable = false)
    private BigDecimal saldoResultante;

}
