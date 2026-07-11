package com.Umbra.TradingApp.common.holdings.service;


import com.Umbra.TradingApp.common.holdings.Entity.HoldingsEntity;
import com.Umbra.TradingApp.common.holdings.dto.HoldingsResponse;
import com.Umbra.TradingApp.common.holdings.repository.HoldingsRepository;
import com.Umbra.TradingApp.common.security.CurrentUserService;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HoldingService {

    private final CurrentUserService currentUserService;
    private final HoldingsRepository holdingsRepository;

    public List<HoldingsResponse> getUserHoldings(){

        UserEntity user = currentUserService.getCurrentUser();

        List<HoldingsEntity> userHoldings = holdingsRepository.findByUserId(user.getId());


        return userHoldings.stream()
                .map(userHolding -> HoldingsResponse.builder()
                        .symbol(userHolding.getStock().getSymbol())
                        .companyName(userHolding.getStock().getCompanyName())
                        .quantity(userHolding.getQuantity())
                        .currentPrice(userHolding.getStock().getCurrentPrice())
                        .marketValue(userHolding.getQuantity().multiply(userHolding.getStock().getCurrentPrice()))
                        .build()
                ).toList();

    }
}
