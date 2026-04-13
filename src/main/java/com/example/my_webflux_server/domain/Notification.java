package com.example.my_webflux_server.domain;

import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "notifications")
@Getter
public class Notification {

    @Id
    @Column("id")
    private UUID id;                    // UUID는 그냥 테스트용으로... 보통 PK UUID 안쓰지...

    @Column("user_id")
    private String userId;              // 타겟 uid

    @Column("title")
    private String title;               // 제목

    @Column("message")
    private String message;             // 메시지

    @Column("created_at")
    private LocalDateTime createdAt;    // 알림 보낸 시간

    public Notification(String userId, String title, String message, LocalDateTime createdAt) {
        this.id = null;
        this.userId = userId;
        this.title = title;
        this.message = message;
        this.createdAt = createdAt;
    }

}
