package com.kafka.poc.consumer;

import com.kafka.poc.entity.User;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;

public class UserConsumer {
    @Inject
    EntityManager em;

    @Incoming("user-registrations")
    @Transactional
    public void consume(String message) {
        String[] parts = message.split(",");
        User user = User.builder()
                .name(parts[0])
                .email(parts[1])
                .build();
        em.persist(user);
    }
}
