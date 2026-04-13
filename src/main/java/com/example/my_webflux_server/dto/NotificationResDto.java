package com.example.my_webflux_server.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResDto(
        UUID id,
        String userId,
        String title,
        String message,
        LocalDateTime createdAt
) {

}
