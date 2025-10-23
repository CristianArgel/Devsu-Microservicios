/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsu.identity.infrastructure.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 *
 * @author cristian.argel
 */
@Component
@RequiredArgsConstructor
public class ClienteProducer {

    private final KafkaTemplate<String, ClienteEvent> kafka;
    @Value("${app.kafka.topic}")
    private String topic;

    public void publish(ClienteEvent event) {
        kafka.send(topic, event.clienteId(), event);
    }
}
