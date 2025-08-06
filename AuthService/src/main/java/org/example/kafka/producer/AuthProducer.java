package org.example.kafka.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.entity.Auth;
import org.example.kafka.model.AuthCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthProducer {
    private final KafkaTemplate<String, AuthCreatedEvent> kafkaTemplate;

    public void sendAuthCreate(Auth auth){
        try {
            kafkaTemplate.send("auth-create","create" ,AuthCreatedEvent.builder()
                    .authId(auth.getId())
                    .email(auth.getEmail())
                    .name(auth.getName())
                    .surname(auth.getSurname())
                    .build());

            log.info("Message sent to auth-create: " + auth);
        }
        catch (Exception e){
            log.error(e.getMessage());
        }

    }
}
