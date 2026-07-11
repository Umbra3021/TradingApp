package com.Umbra.TradingApp.common.stock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockResponse {

    private String symbol;
    private String companyName;
    private String currentPrice;
}
