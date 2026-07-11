package com.Umbra.TradingApp.common.holdings.controller;

import com.Umbra.TradingApp.common.holdings.dto.HoldingsResponse;
import com.Umbra.TradingApp.common.holdings.service.HoldingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/holdings")
@RequiredArgsConstructor
public class HoldingController {

    private final HoldingService holdingService;

    @GetMapping
    public List<HoldingsResponse> getuserHoldings(){

        return holdingService.getUserHoldings();
    }
}
