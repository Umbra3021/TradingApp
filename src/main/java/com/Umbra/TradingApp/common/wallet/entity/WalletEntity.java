package com.Umbra.TradingApp.common.wallet.entity;

import com.Umbra.TradingApp.common.Base.BaseEntity;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "wallets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WalletEntity extends BaseEntity {

    @Column(nullable = false)
    private BigDecimal balance;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id" ,nullable = false,unique = true)
    private UserEntity user;

}
