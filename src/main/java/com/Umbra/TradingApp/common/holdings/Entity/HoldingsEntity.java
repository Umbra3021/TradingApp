package com.Umbra.TradingApp.common.holdings.Entity;


import com.Umbra.TradingApp.common.Base.BaseEntity;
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
@Table(name = "holdings",uniqueConstraints = {
        @UniqueConstraint( columnNames = {"user_id","stock_id"})
})
public class HoldingsEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    private StockEntity stock;

    @Column(nullable = false,
            precision = 19,
            scale = 8)
    private BigDecimal quantity;
}
