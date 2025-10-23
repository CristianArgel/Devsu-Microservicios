/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.input.web;

import com.devsu.account.application.service.ReporteService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

/**
 *
 * @author cristian.argel
 */
@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService service;

    @GetMapping
    public Map<String, Object> generar(
            @RequestParam LocalDate desde,
            @RequestParam LocalDate hasta,
            @RequestParam @NotBlank String cliente
    ) {
        return service.generar(desde, hasta, cliente);
    }
}
