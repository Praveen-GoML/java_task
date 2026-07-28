package com.day1.phase4.advice;



import com.day1.phase4.exception.EmployeeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class GlobalExceptionHandler {



    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handleEmployeeNotFound(
            EmployeeNotFoundException exception
    ) {


        return new ResponseEntity<>(
                exception.getMessage(),
                HttpStatus.NOT_FOUND
        );

    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(
            Exception exception
    ) {


        return new ResponseEntity<>(
                "Something went wrong: "
                        + exception.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );

    }


}