package com.epam.campus;

interface NotificationFactory {
    Sender createSender();
    Formatter createFormatter();
}

