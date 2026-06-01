package com.customerstream.profileservice.dto;

import java.time.LocalDateTime;

public class CustomerEvent {

    private String eventType;
    private String customerEmail;
    private LocalDateTime timestamp;

    public CustomerEvent() {
    }

    public CustomerEvent(
            String eventType,
            String customerEmail,
            LocalDateTime timestamp) {

        this.eventType = eventType;
        this.customerEmail = customerEmail;
        this.timestamp = timestamp;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "CustomerEvent{" +
                "eventType='" + eventType + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}