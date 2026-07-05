package com.Umbra.TradingApp.common.stock.entity;

import com.Umbra.TradingApp.common.Base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "stocks")
public class StockEntity extends BaseEntity {

    @Column(nullable = false,unique = true)
    private String symbol;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal currentPrice;
}
