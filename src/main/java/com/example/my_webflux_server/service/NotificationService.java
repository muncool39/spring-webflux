package com.example.my_webflux_server.service;

import com.example.my_webflux_server.domain.Notification;
import com.example.my_webflux_server.dto.NotificationCrateDto;
import com.example.my_webflux_server.dto.NotificationResDto;
import com.example.my_webflux_server.repo.NotificationRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepo notificationRepo;

    // 알림기능이란... 알림 객체(TCP 관리) 만들어서 서버에서 관리.
    // 서버 -> 클라이언트로 TCP/HTTP 보냄 <- 을 관리하는게 Sinks
    private final Sinks.Many<NotificationResDto> sinks = Sinks
            .many().multicast().directBestEffort(); // 알림, 구독 객체

    // pub-sub 역할을 통해 데이터를 주고받음.
    // 중간에 Subscription가 있어야 백프러셔 문제가 제어된다.
    // Mono/Flux (pub-sub) + spring webFlux (subscription) 같이 상호작용해서 제어한다. <- Reactive streams 구조

    // 알림 생성
    public Mono<NotificationResDto> createAlarm(NotificationCrateDto dto) {
        Notification notification = new Notification(
                dto.senderId(), dto.title(), dto.toString(), LocalDateTime.now()
        );

        // DB 저장 로직
        // webFlux가 Subscription가 역할을 하니까
        // = sub -> onsubcribe(이게 호출되어야 실제 db 반영) -> request(n) 자동으로 호출
        return notificationRepo.save(notification)
                .map(this::toResponse)
                .doOnNext(this::publish);   // map에서 return 된 값을 하나씩 publish에 넘김
    }

    // 실제로 알림을 보냄
    private void publish(NotificationResDto resDto) {
        sinks.tryEmitNext(resDto);
    }

    // entity -> dto
    private NotificationResDto toResponse(Notification notification) {
        return new NotificationResDto(
                notification.getId(),
                notification.getUserId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getCreatedAt()
        );
    }
    
}



