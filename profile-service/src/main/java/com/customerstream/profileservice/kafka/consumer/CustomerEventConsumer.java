package com.customerstream.profileservice.kafka.consumer;
import com.customerstream.profileservice.dto.CustomerEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class CustomerEventConsumer {

    private static final Logger logger =
            LoggerFactory.getLogger(CustomerEventConsumer.class);

    @KafkaListener(
            topics = "customer-events",
            groupId = "customer-group"
    )
    public void consume(CustomerEvent event) {

        logger.info(
                "Received Event: {} | {} | {}",
                event.getEventType(),
                event.getCustomerEmail(),
                event.getTimestamp()
        );
    }
}