/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.domain;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author cristian.argel
 */
class ClienteTest {

    @Test
    void desactivarDejaEstadoFalse() {
        Cliente c = new Cliente();
        c.setEstado(true);
        c.desactivar();
        assertFalse(c.isEstado());
    }
}
