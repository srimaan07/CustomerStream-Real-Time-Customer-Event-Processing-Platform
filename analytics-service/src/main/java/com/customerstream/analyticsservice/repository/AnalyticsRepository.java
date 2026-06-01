package com.customerstream.analyticsservice.repository;

import com.customerstream.analyticsservice.entity.AnalyticsRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository
        extends JpaRepository<AnalyticsRecord, Long> {
}