package com.freighthub.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String,Object> handleValidationException(
            MethodArgumentNotValidException ex){

        Map<String,Object> error=new HashMap<>();

        error.put("timestamp",LocalDateTime.now());

        error.put("status",400);

        error.put("message",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage());

        return error;

    }
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(UserAlreadyExistsException.class)
    public Map<String,Object> handleUserAlreadyExists(
            UserAlreadyExistsException ex){

        Map<String,Object> error=new HashMap<>();

        error.put("timestamp",LocalDateTime.now());

        error.put("status",409);

        error.put("message",ex.getMessage());

        return error;

    }

}