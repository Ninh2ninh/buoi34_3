package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(
            @PathVariable Integer id,
            @RequestHeader("X-Client-Version") String clientVersion) {

        Map<String, Object> response = new HashMap<>();
        response.put("userId", id);
        response.put("clientVersion", clientVersion);

        return ResponseEntity.ok(response);
    }
}
