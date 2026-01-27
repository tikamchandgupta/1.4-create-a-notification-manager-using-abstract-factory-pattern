package com.epam.campus;

abstract class INotification {
    Formatter formatter;
    Sender sender;
    abstract public void sendMessage(String message);
}
