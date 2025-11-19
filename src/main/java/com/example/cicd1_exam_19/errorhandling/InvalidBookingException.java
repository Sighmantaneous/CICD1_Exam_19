package com.example.cicd1_exam_19.errorhandling;

public class InvalidBookingException extends RuntimeException{

    private String field;
    private String message;

    public InvalidBookingException(String message){

    super(message);

    }
}
