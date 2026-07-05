package com.Umbra.TradingApp.common.transaction.entity;

import com.Umbra.TradingApp.common.Base.BaseEntity;
import com.Umbra.TradingApp.common.transaction.enums.TransactionType;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionEntity extends BaseEntity {

    @Column(nullable = false,precision = 19,scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id",nullable = false)
    private WalletEntity wallet;

}
