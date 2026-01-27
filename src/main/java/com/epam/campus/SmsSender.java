package com.epam.campus;

public class SmsSender implements Sender{
    public void send(String message){
        System.out.println("Sending the Sms");
    }
}
