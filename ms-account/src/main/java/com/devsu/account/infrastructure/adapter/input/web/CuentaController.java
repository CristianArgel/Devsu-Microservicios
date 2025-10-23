/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.input.web;

import com.devsu.account.domain.Cuenta;
import com.devsu.account.infrastructure.adapter.output.persistence.ClienteViewRepository;
import com.devsu.account.infrastructure.adapter.output.persistence.CuentaRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

/**
 *
 * @author cristian.argel
 */
@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaRepository cuentas;
    private final ClienteViewRepository clientes;

    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Cuenta req) {
        var cli = clientes.findById(req.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no registrado"));
        if (!cli.isEstado()) {
            throw new IllegalStateException("Cliente inactivo");
        }
        // Verificar existencia Cuenta
        if (cuentas.existsById(req.getNumeroCuenta())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "CONFLICT",
                            "message", "El número de cuenta " + req.getNumeroCuenta() + " ya existe."
                    ));
        }
        if (req.getSaldo() == null) {
            req.setSaldo(BigDecimal.ZERO);
        }
        var creada = cuentas.save(req);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Cuenta creada exitosamente",
                        "numeroCuenta", creada.getNumeroCuenta(),
                        "clienteId", creada.getClienteId(),
                        "saldo", creada.getSaldo()
                ));
    }

    @GetMapping("/{numero}")
    public Cuenta obtener(@PathVariable @NotBlank String numero) {
        return cuentas.findById(numero)
                .orElseThrow(() -> new EntityNotFoundException("Cuenta no existe"));
    }

    @PutMapping("/{numero}/estado")
    public Cuenta cambiarEstado(@PathVariable String numero, @RequestParam boolean estado) {
        var c = obtener(numero);
        c.setEstado(estado);
        return cuentas.save(c);
    }
}
