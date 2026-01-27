package com.epam.campus;

class ISmsNotification extends INotification{
    public ISmsNotification(){
        this.formatter = new SmsFormatter();
        this.sender = new SmsSender();
    }
    public void sendMessage(String message){
        String formttedMessage = formatter.format(message);
        sender.send(formttedMessage);
    }
}
