package com.jay.BookMyShow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import javax.xml.crypto.Data;

@ControllerAdvice

public class GlobalExceptionalHandler{


    public ResponseEntity<?>responseNotFoundException(ResourceNotFoundException ex, WebRequest request){
        new ErrorResponse(new Data(), HttpStatus.NOT_FOUND.value(),
                "Not found", ex.getMessage(), request.getDescription(false));



    }
}
