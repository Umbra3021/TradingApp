package com.Umbra.TradingApp.common.globalExceptionHandler;

import com.Umbra.TradingApp.common.holdings.exception.HoldingNotFoundException;
import com.Umbra.TradingApp.common.holdings.exception.InsufficientStocks;
import com.Umbra.TradingApp.common.orders.exception.StockNotFoundException;
import com.Umbra.TradingApp.common.orders.exception.StockPriceChangedException;
import com.Umbra.TradingApp.common.user.exception.InvalidUserNameorPasswordException;
import com.Umbra.TradingApp.common.user.exception.UserAlreadyExistsException;
import com.Umbra.TradingApp.common.wallet.Exception.InsufficientFundsException;
import com.Umbra.TradingApp.common.wallet.Exception.WalletNotFoundException;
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

    @ExceptionHandler(HoldingNotFoundException.class)
    public ResponseEntity<String> HoldingNotFound(HoldingNotFoundException excep){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(excep.getMessage());
    }

    @ExceptionHandler(InsufficientStocks.class)
    public ResponseEntity<String> InsufficientStocks(InsufficientStocks excep){
        return  ResponseEntity.status(HttpStatus.CONFLICT)
                .body(excep.getMessage());
    }


}
