package com.Umbra.TradingApp.common.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<String> handleUserAlreadyExists(UserAlreadyExistsException excep){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(excep.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException excep){

        Map<String,String> errors = new HashMap<>();

       excep.getBindingResult().getFieldErrors()
               .forEach(error -> errors.put(error.getField(),error.getDefaultMessage()));

       return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(InvalidUserNameorPasswordException.class)
    public ResponseEntity<String> handleInvalidUsernameOrPassword(InvalidUserNameorPasswordException excep){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(excep.getMessage());
    }
}
