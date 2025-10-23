/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.messaging;

/**
 *
 * @author cristian.argel
 */
public record ClienteEvent(
        String clienteId,
        String nombre,
        String identificacion,
        Boolean estado,
        String op) {

}
