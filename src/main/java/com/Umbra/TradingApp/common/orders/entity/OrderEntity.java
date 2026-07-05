package com.Umbra.TradingApp.common.orders.entity;

import com.Umbra.TradingApp.common.Base.BaseEntity;
import com.Umbra.TradingApp.common.orders.enums.OrderTypes;
import com.Umbra.TradingApp.common.orders.enums.StatusTypes;
import com.Umbra.TradingApp.common.stock.entity.StockEntity;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Orders")
public class OrderEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id",nullable = false)
    private StockEntity stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderTypes orderType;

    @Column(nullable = false,precision = 19, scale = 8)
    private BigDecimal quantity;


    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal requestedPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusTypes status;

}
