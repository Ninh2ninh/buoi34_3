package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    @GetMapping
    public ResponseEntity<?> getTags(
            @RequestParam List<String> tags) {

        return ResponseEntity.ok(tags);
    }

}
