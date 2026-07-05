package com.Umbra.TradingApp.common.user.exception;

public class InvalidUserNameorPasswordException extends RuntimeException {

    public InvalidUserNameorPasswordException(String message){
        super(message);
    }
}
