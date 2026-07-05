package com.Umbra.TradingApp.common.wallet.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<String> walletNotFound(WalletNotFoundException excep){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(excep.getMessage());
    }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<String> handleInsufficientFunds(InsufficientFundsException excep){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(excep.getMessage());
    }
}
