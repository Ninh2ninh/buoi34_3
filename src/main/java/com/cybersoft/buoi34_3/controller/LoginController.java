package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/login-form")
public class LoginController {
    @PostMapping
    public ResponseEntity<?> login(
            @RequestParam String username,
            @RequestParam String password) {

        Map<String, String> response = new HashMap<>();
        response.put("username", username);
        response.put("password", password);

        return ResponseEntity.ok(response);
    }
}
