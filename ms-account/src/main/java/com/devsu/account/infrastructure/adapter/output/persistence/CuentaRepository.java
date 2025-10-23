/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.output.persistence;

import com.devsu.account.domain.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author cristian.argel
 */
public interface CuentaRepository extends JpaRepository<Cuenta, String> {
    
}
