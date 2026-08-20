package com.ecommerce.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.user.service.UserProfileService;

@RestController
@RequestMapping("/api/v1/userprofiles")
public class UserProfileController {

    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<String> getUserProfile() {
        return ResponseEntity.ok("UserProfile Service is running!");
    }
}
