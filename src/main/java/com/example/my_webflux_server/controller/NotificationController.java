package com.example.my_webflux_server.controller;

import com.example.my_webflux_server.dto.NotificationCrateDto;
import com.example.my_webflux_server.dto.NotificationResDto;
import com.example.my_webflux_server.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public Mono<NotificationResDto> createAlarm(@Valid @RequestBody NotificationCrateDto dto) {
        return notificationService.createAlarm(dto);
    }
}















