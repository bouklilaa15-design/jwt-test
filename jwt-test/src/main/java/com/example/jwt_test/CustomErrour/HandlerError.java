package com.example.jwt_test.CustomErrour;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class HandlerError {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<GlobalResponce<?>> handleNoResourceFoundException(NoResourceFoundException ex){
        List<GlobalResponce.ErrorItem> error = new ArrayList<>(List.of(new GlobalResponce.ErrorItem(ex.getMessage())));
        return new ResponseEntity<>(new GlobalResponce<>(error), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CustomError.class)
    public ResponseEntity<GlobalResponce<?> > handleCustomError(CustomError ex){
        List<GlobalResponce.ErrorItem> error = new ArrayList<>(List.of(new GlobalResponce.ErrorItem(ex.getMessage())));
        return new ResponseEntity<>(new GlobalResponce<>(error), HttpStatus.resolve(ex.getCode()));
    }
}
