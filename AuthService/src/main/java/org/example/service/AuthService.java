package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.response.AuthResponseDto;
import org.example.entity.Auth;
import org.example.exception.AuthException;
import org.example.exception.ErrorType;
import org.example.kafka.producer.AuthProducer;
import org.example.repository.AuthRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;
    private final AuthProducer authProducer;

    public AuthResponseDto save(String name, String surname, String email, String password) {

        if (authRepository.existsByEmail(email)) {
            throw new AuthException(ErrorType.EMAIL_ALREADY_EXISTS);
        }

        Auth auth = authRepository.save(Auth.builder()
                .email(email)
                .password(password)
                .name(name)
                .surname(surname)
                .build());


        authProducer.sendAuthCreate(auth);

        return AuthResponseDto.builder()
                .email(auth.getEmail())
                .password(auth.getPassword())
                .build();
    }
}
