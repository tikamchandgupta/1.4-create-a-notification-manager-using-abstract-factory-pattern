package com.epam.campus;

class IEmailNotification extends INotification{
    public IEmailNotification(){
        this.sender = new EmailSender();
        this.formatter = new EmailFormatter();
    }
    public void sendMessage(String message){
        String formattedMessage = formatter.format(message);
        sender.send(formattedMessage);
    }
}
