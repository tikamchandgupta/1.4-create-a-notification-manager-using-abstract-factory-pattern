package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        INotification emailNotification = new IEmailNotification();
        emailNotification.sendMessage("hello");
        INotification smsNotification = new ISmsNotification();
        smsNotification.sendMessage("hi");
    }
}
