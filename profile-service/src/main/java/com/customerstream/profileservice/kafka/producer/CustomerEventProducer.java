package com.customerstream.profileservice.kafka.producer;

import com.customerstream.profileservice.dto.CustomerEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerEventProducer {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerEventProducer.class);

    private static final String TOPIC = "customer-events";

    private final KafkaTemplate<String, CustomerEvent> kafkaTemplate;

    public CustomerEventProducer(
            KafkaTemplate<String, CustomerEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(CustomerEvent event) {

        kafkaTemplate.send(TOPIC, event);

        logger.info("Event Sent Successfully: {}", event);
    }
}