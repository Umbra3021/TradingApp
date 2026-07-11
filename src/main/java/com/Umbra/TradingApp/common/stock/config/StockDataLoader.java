package com.Umbra.TradingApp.common.stock.config;

import com.Umbra.TradingApp.common.stock.entity.StockEntity;
import com.Umbra.TradingApp.common.stock.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class StockDataLoader {

    private final StockRepository stockRepository;

    @Bean
    public CommandLineRunner loadStocks() {
        return args -> {

            if (stockRepository.count() > 0) {
                return;
            }

            List<StockEntity> stocks = List.of(

                    StockEntity.builder()
                            .symbol("AAPL")
                            .companyName("Apple Inc.")
                            .currentPrice(new BigDecimal("200.00"))
                            .build(),

                    StockEntity.builder()
                            .symbol("MSFT")
                            .companyName("Microsoft Corporation")
                            .currentPrice(new BigDecimal("450.00"))
                            .build(),

                    StockEntity.builder()
                            .symbol("GOOGL")
                            .companyName("Alphabet Inc.")
                            .currentPrice(new BigDecimal("180.00"))
                            .build(),

                    StockEntity.builder()
                            .symbol("NVDA")
                            .companyName("NVIDIA Corporation")
                            .currentPrice(new BigDecimal("900.00"))
                            .build(),

                    StockEntity.builder()
                            .symbol("TSLA")
                            .companyName("Tesla Inc.")
                            .currentPrice(new BigDecimal("250.00"))
                            .build()
            );

            stockRepository.saveAll(stocks);

            System.out.println("Stock data loaded successfully.");
        };
    }
}

