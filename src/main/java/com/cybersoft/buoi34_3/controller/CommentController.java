package com.cybersoft.buoi34_3.controller;

import com.cybersoft.buoi34_3.entity.CommentEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @PostMapping
    public ResponseEntity<?> createComment(
            @RequestParam Integer postId,
            @RequestBody CommentEntity request) {

        Map<String, Object> response = new HashMap<>();
        response.put("postId", postId);
        response.put("content", request.getContent());

        return ResponseEntity.ok(response);
    }
}
