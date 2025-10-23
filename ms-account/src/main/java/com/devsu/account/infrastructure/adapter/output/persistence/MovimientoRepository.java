/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.output.persistence;

import com.devsu.account.domain.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author cristian.argel
 */
public interface MovimientoRepository extends JpaRepository<Movimiento, UUID> {

    List<Movimiento> findByNumeroCuentaAndFechaBetweenOrderByFechaAsc(String numeroCuenta, Instant desde, Instant hasta);

    List<Movimiento> findByNumeroCuentaOrderByFechaDesc(String numeroCuenta);

}
