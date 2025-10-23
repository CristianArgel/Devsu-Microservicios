/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.application.service;

import com.devsu.account.domain.Cuenta;
import com.devsu.account.domain.Movimiento;
import com.devsu.account.infrastructure.adapter.output.persistence.CuentaRepository;
import com.devsu.account.infrastructure.adapter.output.persistence.MovimientoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 *
 * @author cristian.argel
 */
@Service
@RequiredArgsConstructor
@Transactional
public class MovimientoService {

    private final CuentaRepository cuentas;
    private final MovimientoRepository movimientos;

    public Movimiento registrar(String numeroCuenta, String tipo, BigDecimal monto) {
        Cuenta cuenta = cuentas.findById(numeroCuenta)
                .orElseThrow(() -> new EntityNotFoundException("Cuenta no existe"));

        if (!cuenta.isEstado()) {
            throw new IllegalStateException("Cuenta inactiva");
        }

        // Monto a valor positivo
        BigDecimal valorAbs = monto.abs();
        BigDecimal nuevoSaldo;

        switch (tipo) {
            case "Deposito" ->
                nuevoSaldo = cuenta.getSaldo().add(valorAbs);
            case "Retiro" -> {
                if (cuenta.getSaldo().compareTo(valorAbs) < 0) {
                    throw new SaldoNoDisponibleException("Saldo no disponible");
                }
                nuevoSaldo = cuenta.getSaldo().subtract(valorAbs);
            }
            default ->
                throw new IllegalArgumentException("Tipo de movimiento inválido (use 'Deposito' o 'Retiro')");
        }

        cuenta.setSaldo(nuevoSaldo);
        cuentas.save(cuenta);

        // Registro movimiento
        Movimiento m = new Movimiento();
        m.setFecha(Instant.now());
        m.setNumeroCuenta(numeroCuenta);
        m.setTipo(tipo);
        m.setValor("Retiro".equals(tipo) ? valorAbs.negate() : valorAbs);
        m.setSaldoResultante(nuevoSaldo);

        return movimientos.save(m);
    }

    @Transactional(readOnly = true)
    public List<Movimiento> obtenerPorCuenta(String numeroCuenta) {
        return movimientos.findByNumeroCuentaOrderByFechaDesc(numeroCuenta);
    }
}
