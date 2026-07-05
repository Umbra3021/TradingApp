package com.Umbra.TradingApp.common.transaction.service;

import com.Umbra.TradingApp.common.security.CurrentUserService;
import com.Umbra.TradingApp.common.transaction.dto.TransactionResponse;
import com.Umbra.TradingApp.common.transaction.entity.TransactionEntity;
import com.Umbra.TradingApp.common.transaction.enums.TransactionType;
import com.Umbra.TradingApp.common.transaction.repository.TransactionRepository;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CurrentUserService currentUserService;


    public TransactionEntity createTransaction(WalletEntity wallet, BigDecimal amount, TransactionType type){

        TransactionEntity transaction = TransactionEntity.builder()
                .wallet(wallet)
                .amount(amount)
                .transactionType(type)
                .build();

        return transactionRepository.save(transaction);
    }

    public List<TransactionResponse> getMyTransaction() {

        UUID currentUserId = currentUserService.getCurrentUser().getId();

        List<TransactionEntity> transactions = transactionRepository.findByWalletUserIdOrderByCreatedATDesc(currentUserId);

        return transactions.stream()
                .map(transaction -> TransactionResponse.builder()
                        .amount(transaction.getAmount())
                        .transactionType(transaction.getTransactionType())
                        .createAT(transaction.getCreatedAT())
                        .build()
                ).toList();

    }
}
