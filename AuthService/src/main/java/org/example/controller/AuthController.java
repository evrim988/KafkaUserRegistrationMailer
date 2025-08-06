package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.response.AuthResponseDto;
import org.example.dto.response.BaseResponse;
import org.example.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<AuthResponseDto>> register(  @RequestParam String name,
                                                                    @RequestParam String surname,
                                                                    @RequestParam String email,
                                                                    @RequestParam String password) {
        return ResponseEntity.ok(BaseResponse.<AuthResponseDto>builder()
                        .code(200)
                        .success(true)
                        .message("Kayıt işlemi başarılı")
                        .data(authService.save(name, surname,email, password))
                .build());
    }
}
