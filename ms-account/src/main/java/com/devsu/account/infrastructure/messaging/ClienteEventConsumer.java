/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.account.infrastructure.messaging;

import com.devsu.account.domain.ClienteView;
import com.devsu.account.infrastructure.adapter.output.persistence.ClienteViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 *
 * @author cristian.argel
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClienteEventConsumer {

    private final ClienteViewRepository repo;

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "ms-account-group")
    public void onEvent(ClienteEvent ev) {
        if (ev == null || ev.clienteId() == null) {
            log.warn("Evento nulo o sin clienteId recibido, se ignora");
            return;
        }

        log.info("Evento recibido desde Kafka: {}", ev);

        switch (ev.op()) {
            case "CREATED", "UPDATED" -> {
                ClienteView cv = repo.findById(ev.clienteId()).orElseGet(ClienteView::new);
                cv.setClienteId(ev.clienteId());
                cv.setNombre(ev.nombre());
                cv.setEstado(Boolean.TRUE.equals(ev.estado()));
                repo.save(cv);
                log.info("ClienteView guardado/actualizado: {}", ev.clienteId());
            }
            case "DELETED" -> {
                repo.findById(ev.clienteId()).ifPresent(c -> {
                    repo.delete(c);
                    log.info("ClienteView eliminado: {}", ev.clienteId());
                });
            }
            default ->
                log.warn("Tipo de operación desconocida: {}", ev.op());
        }
    }
}
