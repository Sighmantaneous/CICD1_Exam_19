package com.example.cicd1_exam_19.errorhandling;

public class DuplicateRegNumberException extends RuntimeException{

   private String field;
   private String message;

   public DuplicateRegNumberException(String message){

       super(message);
   }
}
