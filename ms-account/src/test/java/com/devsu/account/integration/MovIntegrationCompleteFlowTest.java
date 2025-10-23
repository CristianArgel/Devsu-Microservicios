/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.integration;

import com.devsu.account.domain.Cuenta;
import com.devsu.account.domain.Movimiento;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import org.springframework.test.context.jdbc.Sql;

/**
 *
 * @author cristian.argel
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Sql(scripts = {"/schema.sql", "/data.sql"})
class MovIntegrationCompleteFlowTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    void integracionCompleta_crearCuentaYDepositar() {
        //Creación
        Map<String, Object> cuentaReq = Map.of("numeroCuenta", "TST200",
                "tipo", "AHORROS",
                "saldo", BigDecimal.ZERO,
                "estado", true,
                "clienteId", "C001"
        );

        ResponseEntity<Cuenta> respCuenta = rest.postForEntity("/api/cuentas", cuentaReq, Cuenta.class);
        assertNotNull(respCuenta);
        assertTrue(respCuenta.getStatusCode() == HttpStatus.CREATED || respCuenta.getStatusCode() == HttpStatus.OK,
                "Debe crear o encontrar cuenta");

        // Depósito
        Map<String, Object> movReq = Map.of(
                "numeroCuenta", "TST200",
                "tipo", "Deposito",
                "monto", BigDecimal.valueOf(700)
        );

        ResponseEntity<Movimiento> respMov = rest.postForEntity("/api/movimientos", movReq, Movimiento.class);
        assertEquals(HttpStatus.CREATED, respMov.getStatusCode(), "Debe registrar el movimiento correctamente");
        assertNotNull(respMov.getBody());
        assertEquals(0, respMov.getBody().getSaldoResultante().compareTo(BigDecimal.valueOf(700)), "El saldo final debe ser 700 después del depósito");
        //Consulta de Movimientos
        ResponseEntity<Movimiento[]> respList = rest.getForEntity("/api/movimientos/TST200", Movimiento[].class);
        assertEquals(HttpStatus.OK, respList.getStatusCode());
        assertNotNull(respList.getBody());
        assertTrue(respList.getBody().length > 0, "Debe existir al menos un movimiento registrado");

        Movimiento mov = respList.getBody()[0];
        assertEquals("Deposito", mov.getTipo());
        assertEquals(0, mov.getSaldoResultante().compareTo(BigDecimal.valueOf(700)),"El saldo final debe ser 700 después del depósito");
    }
}
