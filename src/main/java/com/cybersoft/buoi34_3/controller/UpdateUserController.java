package com.cybersoft.buoi34_3.controller;

import com.cybersoft.buoi34_3.entity.UpdateUserEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UpdateUserController {
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Integer id,
            @RequestBody UpdateUserEntity request) {

        Map<String, Object> response = new HashMap<>();
        response.put("userId", id);
        response.put("newEmail", request.getEmail());

        return ResponseEntity.ok(response);
    }
}
