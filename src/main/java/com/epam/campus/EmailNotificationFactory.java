package com.epam.campus;

class EmailNotificationFactory implements NotificationFactory {
    public Sender createSender() {
        return new EmailSender();
    }

    public Formatter createFormatter() {
        return new EmailFormatter();
    }
}