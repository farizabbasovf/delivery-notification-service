package com.example.deliverynotificationservice.config;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ORDER_CREATED_NOTIFICATION_QUEUE  = "order.created.notification.queue";
    public static final String ORDER_ASSIGNED_NOTIFICATION_QUEUE = "order.assigned.notification.queue";
    public static final String ORDER_DELIVERED_NOTIFICATION_QUEUE = "order.delivered.notification.queue";

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(RabbitTemplate rabbitTemplate) {
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
