package org.example.kafka.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.entity.Mail;
import org.example.kafka.model.AuthCreatedEvent;
import org.example.service.MailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthConsumer {
    private final MailService mailService;

    @KafkaListener(id = "email-service",topics = "auth-create")
    public void authConsume(AuthCreatedEvent model) {

        try {
            mailService.sendMail(Mail.builder()
                    .authId(model.getAuthId())
                    .mailFrom("kafkaexample@gmail.com")
                    .mailTo(model.getEmail())
                    .mailSubject("Bilgilendirme")
                    .text("Hoşgeldiniz! " + model.getName() + " " + model.getSurname().toUpperCase())
                    .build());

        } catch (Exception e) {
            log.error("Hata: " + e.getMessage());
        }

    }
}
