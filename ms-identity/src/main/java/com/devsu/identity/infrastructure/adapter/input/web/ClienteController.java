/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.infrastructure.adapter.input.web;

import com.devsu.identity.application.service.ClienteService;
import com.devsu.identity.domain.Cliente;
import com.devsu.identity.domain.Persona;
import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author cristian.argel
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(c));
    }

    @GetMapping("/{clienteId}")
    public Cliente obtener(@PathVariable String clienteId) {
        return service.obtener(clienteId);
    }

    @PutMapping("/{clienteId}/estado")
    public Cliente cambiarEstado(@PathVariable String clienteId, @RequestParam boolean estado) {
        return service.cambiarEstado(clienteId, estado);
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable String clienteId) {
        service.eliminar(clienteId);
        return ResponseEntity.ok(Map.of("message", "Cliente eliminado exitosamente",
                "clienteId", clienteId
        ));
    }
}
