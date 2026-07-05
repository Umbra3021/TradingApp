package com.Umbra.TradingApp.common.orders.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuyOrderRequest {

    @NotBlank
    private String symbol;

    @NotBlank
    @DecimalMin("0.00000001")
    private BigDecimal quantity;

    @NotBlank
    @DecimalMin("0.01")
    @Digits(integer = 17, fraction = 2)
    private BigDecimal price;
}
