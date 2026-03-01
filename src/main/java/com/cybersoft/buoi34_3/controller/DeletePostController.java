package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/posts")
public class DeletePostController {
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(
            @PathVariable Integer id,
            @RequestHeader("Authorization") String authHeader) {

        Map<String, Object> response = new HashMap<>();
        response.put("deletedPostId", id);
        response.put("token", authHeader);

        return ResponseEntity.ok(response);
    }
}
