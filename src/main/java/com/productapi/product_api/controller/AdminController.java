package com.productapi.product_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    @GetMapping("/test")
    public String adminTest() {
        return "Admin Access Granted";
    }
}