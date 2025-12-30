package org.example.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/internal/users")
public class InternalUserController {

    @Autowired
    private org.example.userservice.service.UserService userService;

    @GetMapping("/{id}/email")
    public ResponseEntity<String> getUserEmailById(@PathVariable Long id) {
        String email = userService.getUserEmailById(id);
        return ResponseEntity.ok(email);
    }

    @GetMapping("/{id}/info")
    public ResponseEntity<Map<String, Object>> getUserInfoById(@PathVariable Long id) {
        Map<String, Object> userInfo = userService.getUserInfoById(id);
        return ResponseEntity.ok(userInfo);
    }
}