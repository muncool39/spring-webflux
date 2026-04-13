package com.example.my_webflux_server.repo;

import com.example.my_webflux_server.domain.Notification;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;


public interface NotificationRepo extends ReactiveCrudRepository<Notification, UUID> {
}
