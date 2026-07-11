package com.Umbra.TradingApp.common.holdings.exception;

public class InsufficientStocks extends RuntimeException{

    public InsufficientStocks(String message){
        super(message);
    }
}
