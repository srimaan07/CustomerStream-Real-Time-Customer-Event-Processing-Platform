package com.customerstream.profileservice.service;

import com.customerstream.profileservice.dto.CustomerEvent;
import com.customerstream.profileservice.dto.CustomerProfileRequest;
import com.customerstream.profileservice.entity.CustomerProfile;
import com.customerstream.profileservice.kafka.producer.CustomerEventProducer;
import com.customerstream.profileservice.repository.CustomerProfileRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerProfileService {

    private final CustomerProfileRepository repository;
    private final CustomerEventProducer producer;

    public CustomerProfileService(
            CustomerProfileRepository repository,
            CustomerEventProducer producer) {

        this.repository = repository;
        this.producer = producer;
    }

    public CustomerProfile createProfile(
            CustomerProfileRequest request) {

        // Convert DTO → Entity
        CustomerProfile profile = new CustomerProfile();

        profile.setName(request.getName());
        profile.setEmail(request.getEmail());
        profile.setCity(request.getCity());

        // Save into PostgreSQL
        CustomerProfile savedProfile =
                repository.save(profile);

        // Create Kafka Event
        CustomerEvent event = new CustomerEvent(
                "CUSTOMER_CREATED",
                savedProfile.getEmail(),
                LocalDateTime.now()
        );

        // Publish Event
        producer.sendEvent(event);

        return savedProfile;
    }

    public List<CustomerProfile> getAllProfiles() {

        return repository.findAll();
    }
}