package org.example.kafka.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.entity.User;
import org.example.kafka.model.AuthCreatedEvent;
import org.example.service.UserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthConsumer {
    private final UserService userService;

    @KafkaListener(id = "user-service",topics = "auth-create")
    public void authConsume(AuthCreatedEvent event) {

        try {
            userService.save(User.builder()
                    .authId(event.getAuthId())
                    .name(event.getName())
                    .surname(event.getSurname())
                    .email(event.getEmail())
                    .build());

            log.info("Kullanıcı Oluşturuldu: " + event);
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }


    }
}
