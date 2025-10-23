/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.adapter.output.persistence;

import com.devsu.account.domain.ClienteView;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 *
 * @author cristian.argel
 */
public interface ClienteViewRepository extends JpaRepository<ClienteView, String> {

    Optional<ClienteView> findByNombreIgnoreCase(String nombre);
}
