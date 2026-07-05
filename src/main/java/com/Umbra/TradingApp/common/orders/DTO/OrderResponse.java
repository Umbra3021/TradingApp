package com.Umbra.TradingApp.common.orders.DTO;

import com.Umbra.TradingApp.common.orders.enums.OrderTypes;
import com.Umbra.TradingApp.common.orders.enums.StatusTypes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private String orderID;
    private String symbol;
    private BigDecimal quantity;
    private BigDecimal price;
    private OrderTypes orderType;
    private StatusTypes status;

}
