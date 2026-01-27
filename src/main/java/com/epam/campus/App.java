package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        NotificationFactory notificationFactory = new EmailNotificationFactory();
        Formatter emailFormatter = notificationFactory.createFormatter();
        Sender emailSender = notificationFactory.createSender();
        String formattedMessage = emailFormatter.format("adfaf");
        emailSender.send(formattedMessage);
    }
}
