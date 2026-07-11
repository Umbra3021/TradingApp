package com.Umbra.TradingApp.common.stock.controller;

import com.Umbra.TradingApp.common.stock.dto.StockResponse;
import com.Umbra.TradingApp.common.stock.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public List<StockResponse> getAllStocks(){

        return stockService.getAllStocks();
    }

    @PostMapping("/{symbol}")
    public StockResponse getStock(@PathVariable String symbol){

        return stockService.getStock(symbol);
    }

}
