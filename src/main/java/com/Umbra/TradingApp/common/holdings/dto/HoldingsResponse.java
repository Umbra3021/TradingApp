package com.Umbra.TradingApp.common.holdings.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HoldingsResponse {

    private String symbol;
    private String companyName;
    private BigDecimal quantity;
    private BigDecimal currentPrice;
    private BigDecimal marketValue;
}
