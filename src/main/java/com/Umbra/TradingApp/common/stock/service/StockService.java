package com.Umbra.TradingApp.common.stock.service;

import com.Umbra.TradingApp.common.orders.exception.StockNotFoundException;
import com.Umbra.TradingApp.common.security.CurrentUserService;
import com.Umbra.TradingApp.common.stock.dto.StockResponse;
import com.Umbra.TradingApp.common.stock.entity.StockEntity;
import com.Umbra.TradingApp.common.stock.repository.StockRepository;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final CurrentUserService currentUserService;

    public List<StockResponse> getAllStocks(){

        UserEntity user = currentUserService.getCurrentUser();

        List<StockEntity> allStocks = stockRepository.findAll();

        return allStocks.stream()
                .map(allStock -> StockResponse.builder()
                        .companyName(allStock.getCompanyName())
                        .symbol(allStock.getSymbol())
                        .currentPrice(String.valueOf(allStock.getCurrentPrice()))
                        .build()
                ).toList();
    }

    public StockResponse getStock(String symbol) {

        UserEntity user = currentUserService.getCurrentUser();
        StockEntity stock = stockRepository.findBySymbol(symbol).orElseThrow(() ->
                new StockNotFoundException("No Such Stock Exists")
        );

        return StockResponse.builder()
                .symbol(stock.getSymbol())
                .companyName(stock.getCompanyName())
                .currentPrice(String.valueOf(stock.getCurrentPrice()))
                .build();
    }
}
