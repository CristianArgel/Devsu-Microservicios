/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.infrastructure.adapter.output.persistence;

import com.devsu.identity.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author cristian.argel
 */
public interface SpringClienteRepository extends JpaRepository<Cliente, UUID> {
    Optional<Cliente> findByClienteId(String clienteId);
    long deleteByClienteId(String clienteId);
}