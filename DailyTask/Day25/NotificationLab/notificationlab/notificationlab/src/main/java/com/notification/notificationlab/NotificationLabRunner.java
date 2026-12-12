package com.notification.notificationlab;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class NotificationLabRunner {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.notification.notificationlab");

        System.out.println("\n=== NOTIFICATION DEMO ===");

        NotificationService service =
                context.getBean(NotificationService.class);

        service.notifyUser("Your scholarship application is approved.");

        System.out.println("\n=== SINGLETON SCOPE ===");

        EmailNotification email1 =
                context.getBean(EmailNotification.class);
        EmailNotification email2 =
                context.getBean(EmailNotification.class);

        System.out.println(System.identityHashCode(email1));
        System.out.println(System.identityHashCode(email2));

        System.out.println("\n=== PROTOTYPE SCOPE ===");

        PrototypeNotificationSender p1 =
                context.getBean(PrototypeNotificationSender.class);
        PrototypeNotificationSender p2 =
                context.getBean(PrototypeNotificationSender.class);

        System.out.println(System.identityHashCode(p1));
        System.out.println(System.identityHashCode(p2));

        context.close();
    }
}