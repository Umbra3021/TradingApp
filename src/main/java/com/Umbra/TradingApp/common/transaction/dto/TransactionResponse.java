package com.Umbra.TradingApp.common.transaction.dto;

import com.Umbra.TradingApp.common.transaction.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    private BigDecimal amount;
    private TransactionType transactionType;
    private LocalDateTime createAT;
}
