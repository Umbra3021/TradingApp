package com.Umbra.TradingApp.common.wallet.service;


import com.Umbra.TradingApp.common.security.CurrentUserService;
import com.Umbra.TradingApp.common.security.CustomUserDetails;
import com.Umbra.TradingApp.common.transaction.enums.TransactionType;
import com.Umbra.TradingApp.common.transaction.service.TransactionService;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import com.Umbra.TradingApp.common.wallet.DTO.WalletResponse;
import com.Umbra.TradingApp.common.wallet.Exception.InsufficientFundsException;
import com.Umbra.TradingApp.common.wallet.Exception.WalletNotFoundException;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import com.Umbra.TradingApp.common.wallet.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionService transactionService;
    private final CurrentUserService currentUserService;


    public WalletEntity createWalletForUser(UserEntity user){

        WalletEntity wallet = WalletEntity.builder()
                .user(user)
                .balance(BigDecimal.ZERO)
                .build();

        return walletRepository.save(wallet);
    }

    public WalletResponse getMyWallet(){


        UUID userId = currentUserService.getCurrentUser().getId();

        WalletEntity wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        return WalletResponse.builder()
                .walletId(wallet.getId().toString())
                .balance(wallet.getBalance())
                .build();

    }

    @Transactional
    public WalletResponse deposit(BigDecimal deposit) {


        UUID userId = currentUserService.getCurrentUser().getId();

        WalletEntity wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        wallet.setBalance(wallet.getBalance().add(deposit));

        walletRepository.save(wallet);

        transactionService.createTransaction(wallet,deposit, TransactionType.DEPOSIT);


        return WalletResponse.builder()
                .walletId(wallet.getId().toString())
                .balance(wallet.getBalance())
                .build();
    }

    @Transactional
    public WalletResponse withdraw(BigDecimal amount){

        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        UUID userId = currentUserService.getCurrentUser().getId();

        WalletEntity wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));


        if(wallet.getBalance().compareTo(amount) < 0){
            throw new InsufficientFundsException("Not enough balance in wallet");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));

        walletRepository.save(wallet);

        transactionService.createTransaction(wallet,amount,TransactionType.WITHDRAWAL);

        return WalletResponse.builder()
                .walletId(wallet.getId().toString())
                .balance(wallet.getBalance())
                .build();
    }
}
