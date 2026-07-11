package com.Umbra.TradingApp.common.holdings.exception;

public class HoldingNotFoundException extends RuntimeException{

    public HoldingNotFoundException(String message){
        super(message);
    }
}
