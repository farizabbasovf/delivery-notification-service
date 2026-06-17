package com.example.deliverynotificationservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {
    public void notifyOrderCreated(String orderId, String customerId) {
        log.info("Notification: Order {} created for customer {}", orderId, customerId);
    }

    public void notifyOrderAssigned(String orderId, String courierId) {
        log.info("Notification: Order {} assigned to courier {}", orderId, courierId);
    }

    public void notifyOrderDelivered(String orderId, String customerId) {
        log.info("Notification: Order {} delivered to customer {}", orderId, customerId);
    }
}
