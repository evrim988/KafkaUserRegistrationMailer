package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.entity.Mail;
import org.example.repository.MailRepository;
import org.springframework.mail.MailException;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailService {
    private final MailRepository mailRepository;
    private final MailSender mailSender;

    public void sendMail(Mail mail) {

        try{
            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(mail.getMailFrom());
            message.setTo(mail.getMailTo());
            message.setSubject(mail.getMailSubject());
            message.setText(mail.getText());

            mailSender.send(message);
            mailRepository.save(mail);

        } catch (MailException exception){
            log.error("Mail Gönderimi Sırasında Hata Oluştu: " + exception.getMessage());
        }

    }

    public List<Mail> findAll() {
        return mailRepository.findAll();
    }
}
