package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.response.BaseResponse;
import org.example.entity.Mail;
import org.example.service.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/mail")
@RequiredArgsConstructor
public class MailController {
    private final MailService mailService;

    @GetMapping("/find-all")
    public ResponseEntity<BaseResponse<List<Mail>>> findAll() {
        return ResponseEntity.ok(BaseResponse.<List<Mail>>builder()
                        .code(200)
                        .success(true)
                        .message("Mail listesi başarıyla getirildi.")
                        .data(mailService.findAll())
                .build());
    }
}
