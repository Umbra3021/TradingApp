package com.Umbra.TradingApp.common.wallet.controller;

import com.Umbra.TradingApp.common.wallet.DTO.WalletRequest;
import com.Umbra.TradingApp.common.wallet.DTO.WalletResponse;
import com.Umbra.TradingApp.common.wallet.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WalletController {


    private final WalletService service;

    @GetMapping
    public WalletResponse getMyWallet(){
        return service.getMyWallet();
    }


    @PostMapping("/deposit")
    public WalletResponse deposit(@Valid @RequestBody WalletRequest request){
        return service.deposit(request.getAmount());
    }

    @PostMapping("/withdraw")
    public WalletResponse withdraw(@Valid @RequestBody WalletRequest request){
        return service.withdraw(request.getAmount());
    }
}
