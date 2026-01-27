package com.epam.campus;

public class SmsFormatter implements Formatter{
    public String format(String message){
        System.out.println("Fomatting the Sms");
        return message;
    }
}
