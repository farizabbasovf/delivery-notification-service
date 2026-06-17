package com.example.deliverynotificationservice.listener;

import com.example.deliverynotificationservice.config.RabbitMQConfig;
import com.example.deliverynotificationservice.event.OrderAssignedEvent;
import com.example.deliverynotificationservice.event.OrderCreatedEvent;
import com.example.deliverynotificationservice.event.OrderDeliveredEvent;
import com.example.deliverynotificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {

    private final NotificationService notificationService;

    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_NOTIFICATION_QUEUE)
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("ORDER_CREATED event received: orderId={}", event.getOrderId());
        notificationService.notifyOrderCreated(event.getOrderId(), event.getCustomerId());
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_ASSIGNED_NOTIFICATION_QUEUE)
    public void handleOrderAssigned(OrderAssignedEvent event) {
        log.info("ORDER_ASSIGNED event received: orderId={}", event.getOrderId());
        notificationService.notifyOrderAssigned(event.getOrderId(), event.getCourierId());
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_DELIVERED_NOTIFICATION_QUEUE)
    public void handleOrderDelivered(OrderDeliveredEvent event) {
        log.info("ORDER_DELIVERED event received: orderId={}", event.getOrderId());
        notificationService.notifyOrderDelivered(event.getOrderId(), event.getCustomerId());
    }
}
