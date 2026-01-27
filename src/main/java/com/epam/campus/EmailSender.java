package com.epam.campus;

public class EmailSender implements Sender {
    public void send(String message){
        System.out.println("Sending the email");
    }
}
