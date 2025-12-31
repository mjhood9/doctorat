package org.example.notificationsservices.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "user-service") // Nom du service dans Eureka
public interface UserServiceClient {
    @GetMapping("/api/internal/users/{id}/email")
    String getUserEmailById(@PathVariable("id") Long id);
}