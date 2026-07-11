package com.Umbra.TradingApp.common.stock.repository;

import com.Umbra.TradingApp.common.stock.entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StockRepository extends JpaRepository<StockEntity, UUID> {

    Optional<StockEntity> findBySymbol(String symbol);

    List<StockEntity> findAll();
}
