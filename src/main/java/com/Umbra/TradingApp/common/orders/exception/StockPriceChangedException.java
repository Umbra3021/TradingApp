package com.Umbra.TradingApp.common.orders.exception;

public class StockPriceChangedException extends RuntimeException{

    public StockPriceChangedException(String message){
        super(message);
    }
}
