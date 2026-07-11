package com.Umbra.TradingApp.common.holdings.repository;

import com.Umbra.TradingApp.common.holdings.Entity.HoldingsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface HoldingsRepository extends JpaRepository<HoldingsEntity, UUID> {

    Optional<HoldingsEntity> findByUserIdAndStockId(UUID userId,UUID stockId);

    List<HoldingsEntity> findByUserId(UUID userId);
}
