/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.input.web;

import com.devsu.account.application.service.MovimientoService;
import com.devsu.account.domain.Movimiento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 *
 * @author cristian.argel
 */
@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService service;

    public record MovimientoReq(
            @NotBlank String numeroCuenta,
            @Pattern(regexp = "Deposito|Retiro", message = "tipo debe ser 'Deposito' o 'Retiro'")
            String tipo,
            @Positive BigDecimal monto) {

    }

    @PostMapping
    public ResponseEntity<Movimiento> registrar(@Valid @RequestBody MovimientoReq req) {
        var mov = service.registrar(req.numeroCuenta(), req.tipo(), req.monto());
        return ResponseEntity.status(HttpStatus.CREATED).body(mov);
    }

    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<?> listarPorCuenta(@PathVariable @NotBlank String numeroCuenta) {
        var movimientos = service.obtenerPorCuenta(numeroCuenta);
        if (movimientos == null || movimientos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "NOT_FOUND",
                            "message", "No existen movimientos registrados para la cuenta " + numeroCuenta
                    ));
        }
        return ResponseEntity.ok(movimientos);
    }
}
