package com.Umbra.TradingApp.common.transaction.controller;

import com.Umbra.TradingApp.common.transaction.dto.TransactionResponse;
import com.Umbra.TradingApp.common.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class transactionController {

    private final TransactionService transactionService;

    @GetMapping
    public List<TransactionResponse> getTransactionList(){

        return transactionService.getMyTransaction();
    }
}
