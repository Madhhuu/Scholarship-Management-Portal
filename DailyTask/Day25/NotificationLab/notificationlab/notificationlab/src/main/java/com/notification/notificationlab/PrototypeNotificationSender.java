package com.notification.notificationlab;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeNotificationSender {

    public PrototypeNotificationSender() {
        System.out.println("Prototype bean created");
    }
}