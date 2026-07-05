package com.Umbra.TradingApp.common.transaction.repository;

import com.Umbra.TradingApp.common.transaction.entity.TransactionEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEntity, UUID> {

    List<TransactionEntity> findByWalletUserIdOrderByCreatedATDesc(UUID userId);
}
