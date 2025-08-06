package org.example.dto.response;

import lombok.Builder;

@Builder
public record UserResponseDto(
        String name,
        String surname,
        String email
) {
}
