package com.nearserve.controller;

import com.nearserve.model.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {
    
    @GetMapping
    public ResponseEntity<ApiResponse<String>> test() {
        ApiResponse<String> response = new ApiResponse<>(
            "success",
            "Test endpoint is working",
            null
        );
        return ResponseEntity.ok(response);
    }
}