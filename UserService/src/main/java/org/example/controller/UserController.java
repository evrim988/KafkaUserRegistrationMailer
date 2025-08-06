package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.response.BaseResponse;
import org.example.dto.response.UserResponseDto;
import org.example.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/find-all")
    public ResponseEntity<BaseResponse<List<UserResponseDto>>> findAll() {
        return ResponseEntity.ok(BaseResponse.<List<UserResponseDto>>builder()
                        .code(200)
                        .success(true)
                        .message("Kullanıcı listesi başarıyla getirildi.")
                        .data(userService.findAll())
                .build());
    }
}
