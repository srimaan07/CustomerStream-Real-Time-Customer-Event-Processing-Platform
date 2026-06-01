package com.customerstream.profileservice.controller;

import com.customerstream.profileservice.dto.CustomerProfileRequest;
import com.customerstream.profileservice.entity.CustomerProfile;
import com.customerstream.profileservice.service.CustomerProfileService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profiles")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerProfileController {

    private final CustomerProfileService service;

    public CustomerProfileController(
            CustomerProfileService service) {

        this.service = service;
    }

    @PostMapping
    public CustomerProfile createProfile(
            @Valid @RequestBody CustomerProfileRequest request) {

        return service.createProfile(request);
    }

    @GetMapping
    public List<CustomerProfile> getAllProfiles() {

        return service.getAllProfiles();
    }
}