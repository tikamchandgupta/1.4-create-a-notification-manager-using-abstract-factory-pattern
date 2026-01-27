package com.epam.campus;

class SmsNotificationFactory implements NotificationFactory {
    public Sender createSender() {
        return new SmsSender();
    }

    public Formatter createFormatter() {
        return new SmsFormatter();
    }
}