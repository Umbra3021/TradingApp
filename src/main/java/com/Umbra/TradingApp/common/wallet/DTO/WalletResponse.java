package com.Umbra.TradingApp.common.wallet.DTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class WalletResponse {
    
    private String walletId;
    private BigDecimal balance;
}
