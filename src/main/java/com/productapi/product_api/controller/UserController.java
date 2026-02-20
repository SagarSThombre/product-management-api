package com.productapi.product_api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @GetMapping("/test")
    public String userTest() {
        return "User Access Granted";
    }
}