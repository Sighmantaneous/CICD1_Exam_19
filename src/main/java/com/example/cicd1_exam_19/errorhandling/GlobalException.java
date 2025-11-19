package com.example.cicd1_exam_19.errorhandling;

import com.example.cicd1_exam_19.model.Drivers;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity <List<ExceptionDetails>> ShowErrorDetails(MethodArgumentNotValidException mae){

        List<ExceptionDetails> errors = new ArrayList<>();

        for(FieldError fielderror : mae.getBindingResult().getFieldErrors()) {
            ExceptionDetails exceptiondetails = new ExceptionDetails();
            exceptiondetails.setFieldName(fielderror.getField());
            exceptiondetails.setFieldMessage(fielderror.getDefaultMessage());
            errors.add(exceptiondetails);
        }
        return ResponseEntity.badRequest().body(errors);

    }
    @ExceptionHandler(DuplicateRegNumberException.class)
    public ResponseEntity <ExceptionDetails> DuplicateError (DuplicateRegNumberException de){

        ExceptionDetails exceptiondetails = new ExceptionDetails();
        exceptiondetails.setFieldName("passengerId");
        exceptiondetails.setFieldMessage(de.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exceptiondetails);
    }

    @ExceptionHandler(BookingNotFoundException.class)
    public ResponseEntity <ExceptionDetails> NotFoundError (BookingNotFoundException bnf){

        ExceptionDetails exceptiondetails = new ExceptionDetails();
        exceptiondetails.setFieldName("passengerId");
        exceptiondetails.setFieldMessage(bnf.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptiondetails);
    }

    @ExceptionHandler(InvalidBookingException.class)
    public ResponseEntity <ExceptionDetails> InvalidBooking (InvalidBookingException ibe){

        ExceptionDetails exceptiondetails = new ExceptionDetails();
        exceptiondetails.setFieldName("passengerId");
        exceptiondetails.setFieldMessage(ibe.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(exceptiondetails);
    }
}
