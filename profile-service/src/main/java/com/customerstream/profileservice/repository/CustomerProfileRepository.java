package com.customerstream.profileservice.repository;

import com.customerstream.profileservice.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerProfileRepository
        extends JpaRepository<CustomerProfile, Long> {

}