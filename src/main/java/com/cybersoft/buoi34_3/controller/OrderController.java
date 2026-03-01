package com.cybersoft.buoi34_3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrder(@PathVariable Integer orderId,
                                      @RequestParam String currency){
        Map<String, Object> response = new HashMap<>();
        response.put("orderId", orderId);
        response.put("currency", currency);

        return ResponseEntity.ok(response);
    }
}
