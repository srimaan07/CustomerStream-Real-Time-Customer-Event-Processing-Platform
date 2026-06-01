package com.customerstream.notificationservice.kafka.consumer;

import com.customerstream.notificationservice.dto.CustomerEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(
            topics = "customer-events",
            groupId = "notification-group"
    )
    public void consume(CustomerEvent event) {

        System.out.println("EMAIL NOTIFICATION SENT TO: "
                + event.getCustomerEmail()
                + " | EVENT: "
                + event.getEventType());
    }
}