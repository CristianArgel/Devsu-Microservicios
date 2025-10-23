/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.application.service;

import com.devsu.account.domain.Cuenta;
import com.devsu.account.domain.Movimiento;
import com.devsu.account.infrastructure.adapter.output.persistence.ClienteViewRepository;
import com.devsu.account.infrastructure.adapter.output.persistence.CuentaRepository;
import com.devsu.account.infrastructure.adapter.output.persistence.MovimientoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.*;

/**
 *
 * @author cristian.argel
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReporteService {

    private final ClienteViewRepository clientes;
    private final CuentaRepository cuentas;
    private final MovimientoRepository movimientos;

    public Map<String, Object> generar(LocalDate desde, LocalDate hasta, String clienteParam) {
        var cliOpt = clientes.findById(clienteParam);
        var cliente = cliOpt.orElseGet(()
                -> clientes.findByNombreIgnoreCase(clienteParam)
                        .orElseThrow(() -> new EntityNotFoundException("Cliente no existe"))
        );

        var cuentasCli = cuentas.findAll().stream()
                .filter(c -> c.getClienteId().equals(cliente.getClienteId()))
                .toList();
        if (cuentasCli.isEmpty()) {
            return Map.of(
                    "cliente", Map.of(
                            "clienteId", cliente.getClienteId(),
                            "nombre", cliente.getNombre(),
                            "estado", cliente.isEstado()
                    ),
                    "mensaje", "El cliente no tiene cuentas registradas"
            );
        }

        Instant iDesde = desde.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant iHasta = hasta.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        var detalle = new ArrayList<Map<String, Object>>();
        boolean tieneMovimientos = false;
        for (Cuenta cta : cuentasCli) {
            List<Movimiento> movs = movimientos
                    .findByNumeroCuentaAndFechaBetweenOrderByFechaAsc(cta.getNumeroCuenta(), iDesde, iHasta);

            if (!movs.isEmpty()) {
                tieneMovimientos = true;
            }

            var movList = movs.stream().map(m -> Map.<String, Object>of(
                    "fecha", m.getFecha().toString(),
                    "tipo", m.getTipo(),
                    "valor", m.getValor(),
                    "saldo", m.getSaldoResultante()
            )).toList();

            var obj = Map.<String, Object>of(
                    "numeroCuenta", cta.getNumeroCuenta(),
                    "tipo", cta.getTipo(),
                    "saldoActual", cta.getSaldo(),
                    "movimientos", movList
            );
            detalle.add(obj);
        }
        if (!tieneMovimientos) {
            return Map.of(
                    "cliente", Map.of("clienteId", cliente.getClienteId(),
                            "nombre", cliente.getNombre(),
                            "estado", cliente.isEstado()
                    ),
                    "rango", Map.of("desde", desde.toString(), "hasta", hasta.toString()),
                    "mensaje", "No se registran movimientos en el rango de fechas solicitado",
                    "cuentas", detalle
            );
        }
        return Map.of(
                "cliente", Map.of("clienteId", cliente.getClienteId(), "nombre", cliente.getNombre(), "estado", cliente.isEstado()),
                "rango", Map.of("desde", desde.toString(), "hasta", hasta.toString()),
                "cuentas", detalle
        );
    }
}
