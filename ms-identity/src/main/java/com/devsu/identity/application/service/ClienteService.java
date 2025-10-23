/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.application.service;

import com.devsu.identity.domain.Cliente;
import com.devsu.identity.infrastructure.adapter.output.persistence.SpringClienteRepository;
import com.devsu.identity.infrastructure.messaging.ClienteEvent;
import com.devsu.identity.infrastructure.messaging.ClienteProducer;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author cristian.argel
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final SpringClienteRepository repo;
    private final ClienteProducer producer;

    @Transactional
    public Cliente crear(Cliente c) {
        if (c.getPasswordHash() == null || c.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException("La contraseña no puede ser nula ni vacía");
        }
        c.setPasswordHash(BCrypt.hashpw(c.getPasswordHash(), BCrypt.gensalt()));
        Cliente saved = repo.save(c);
        producer.publish(ClienteEvent.from(saved, "CREATED"));
        return saved;
    }
    @Transactional(readOnly = true)
    public Cliente obtener(String clienteId) {
        return repo.findByClienteId(clienteId)
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado"));
    }

    @Transactional
    public Cliente cambiarEstado(String clienteId, boolean estado) {
        Cliente c = obtener(clienteId);
        c.setEstado(estado);
        Cliente saved = repo.save(c);
        producer.publish(ClienteEvent.from(saved, "UPDATED"));
        return saved;
    }

   @Transactional
    public void eliminar(String clienteId) {
        long deleted = repo.deleteByClienteId(clienteId);
        if (deleted == 0) {
            throw new jakarta.persistence.EntityNotFoundException("Cliente no encontrado");
        }
        producer.publish(new ClienteEvent(clienteId, null, null, false, "DELETED"));
    }
}
