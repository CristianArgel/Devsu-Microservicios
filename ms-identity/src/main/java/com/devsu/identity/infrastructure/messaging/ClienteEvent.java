/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.infrastructure.messaging;

import com.devsu.identity.domain.Cliente;

/**
 *
 * @author cristian.argel
 */
public record ClienteEvent(
        String clienteId,
        String nombre,
        String identificacion,
        Boolean estado,
        String op
) {
    public static ClienteEvent from(Cliente c, String op) {
        return new ClienteEvent(
                c.getClienteId(),
                c.getPersona().getNombre(),
                c.getPersona().getIdentificacion(),
                c.isEstado(),
                op
        );
    }
}
