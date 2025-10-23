/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.UUID;

/**
 *
 * @author cristian.argel
 */
@Entity
@Table(name = "persona")
@Getter
@Setter
@NoArgsConstructor
public class Persona {

    @Id
    private UUID id = UUID.randomUUID();
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private String genero;
    @Column(nullable = false)
    private int edad;
    @Column(nullable = false, unique = true)
    private String identificacion;
    @Column(nullable = false)
    private String direccion;
    @Column(nullable = false)
    private String telefono;
}
