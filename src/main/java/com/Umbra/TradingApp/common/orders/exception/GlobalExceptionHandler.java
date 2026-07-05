package com.Umbra.TradingApp.common.orders.exception;

import com.Umbra.TradingApp.common.user.exception.InvalidUserNameorPasswordException;
import com.Umbra.TradingApp.common.user.exception.UserAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StockNotFoundException.class)
    public ResponseEntity<String> stockNotFound(StockNotFoundException excep){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(excep.getMessage());
    }

    @ExceptionHandler(StockPriceChangedException.class)
    public ResponseEntity<String> stockPriceChanged(StockPriceChangedException excep){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(excep.getMessage());
    }

}
