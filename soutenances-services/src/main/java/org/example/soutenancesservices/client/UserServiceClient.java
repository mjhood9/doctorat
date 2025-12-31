package org.example.soutenancesservices.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "user-service") // Nom du service dans Eureka
public interface UserServiceClient {
    @GetMapping("/api/internal/users/{id}/email")
    String getUserEmailById(@PathVariable("id") Long id);
    
    @GetMapping("/api/internal/users/{id}/info")
    Map<String, Object> getUserInfoById(@PathVariable("id") Long id);
}