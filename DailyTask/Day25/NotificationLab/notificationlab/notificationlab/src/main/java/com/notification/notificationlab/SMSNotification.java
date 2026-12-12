package com.notification.notificationlab;

import org.springframework.stereotype.Component;

@Component
public class SMSNotification implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}