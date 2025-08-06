package org.example.dto.response;

import lombok.Builder;

@Builder
public record AuthResponseDto(
        String email,
        String password
) {
}
