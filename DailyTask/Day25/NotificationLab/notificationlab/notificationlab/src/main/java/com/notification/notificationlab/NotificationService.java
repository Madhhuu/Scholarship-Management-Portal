package com.notification.notificationlab;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender sender;

    public NotificationService(
            @Qualifier("emailNotification") NotificationSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.sendNotification(message);
    }
}