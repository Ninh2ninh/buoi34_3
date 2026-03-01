package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/filters")
public class FilterController {
    @GetMapping
    public ResponseEntity<?> getFilters(
            @RequestParam Map<String, String> filters) {

        return ResponseEntity.ok(filters);
    }
}
