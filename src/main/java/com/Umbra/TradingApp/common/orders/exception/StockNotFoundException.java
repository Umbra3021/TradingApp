package com.Umbra.TradingApp.common.orders.exception;

public class StockNotFoundException extends RuntimeException{

    public StockNotFoundException(String message){
        super(message);
    }
}
