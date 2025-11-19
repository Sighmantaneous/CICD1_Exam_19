package com.example.cicd1_exam_19.errorhandling;

public class BookingNotFoundException extends RuntimeException{

    private String name;
    private String message;

    public  BookingNotFoundException(String message){

        super(message);

    }
}
