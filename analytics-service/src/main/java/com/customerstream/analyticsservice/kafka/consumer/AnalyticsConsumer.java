package com.customerstream.analyticsservice.kafka.consumer;

import com.customerstream.analyticsservice.entity.AnalyticsRecord;
import com.customerstream.analyticsservice.repository.AnalyticsRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsConsumer {

    private final AnalyticsRepository repository;

    public AnalyticsConsumer(AnalyticsRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(
            topics = "customer-events",
            groupId = "analytics-group"
    )
    public void consume(String event) {

        AnalyticsRecord record = new AnalyticsRecord();

        record.setEventType("CUSTOMER_CREATED");
        record.setCustomerEmail(event);

        repository.save(record);

        System.out.println("Analytics Event Saved: " + event);
    }
}