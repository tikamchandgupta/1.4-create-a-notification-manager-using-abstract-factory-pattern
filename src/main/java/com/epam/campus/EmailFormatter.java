package com.epam.campus;

public class EmailFormatter implements Formatter{
    public String format(String message){
        System.out.println("Formatted the email");
        return message;
    }
}
