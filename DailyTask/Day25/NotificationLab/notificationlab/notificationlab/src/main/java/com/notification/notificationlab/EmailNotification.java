package com.notification.notificationlab;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotification implements NotificationSender {

    @PostConstruct
    public void init() {
        System.out.println("EmailNotification bean initialized");
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("EmailNotification bean destroyed");
    }
}