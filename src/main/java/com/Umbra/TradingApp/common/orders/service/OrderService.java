package com.Umbra.TradingApp.common.orders.service;

import com.Umbra.TradingApp.common.holdings.Entity.HoldingsEntity;
import com.Umbra.TradingApp.common.holdings.exception.HoldingNotFoundException;
import com.Umbra.TradingApp.common.holdings.exception.InsufficientStocks;
import com.Umbra.TradingApp.common.holdings.repository.HoldingsRepository;
import com.Umbra.TradingApp.common.orders.DTO.OrderRequest;
import com.Umbra.TradingApp.common.orders.DTO.OrderResponse;
import com.Umbra.TradingApp.common.orders.entity.OrderEntity;
import com.Umbra.TradingApp.common.orders.enums.OrderTypes;
import com.Umbra.TradingApp.common.orders.enums.StatusTypes;
import com.Umbra.TradingApp.common.orders.exception.StockNotFoundException;
import com.Umbra.TradingApp.common.orders.exception.StockPriceChangedException;
import com.Umbra.TradingApp.common.orders.repository.OrderRepository;
import com.Umbra.TradingApp.common.security.CurrentUserService;
import com.Umbra.TradingApp.common.stock.entity.StockEntity;
import com.Umbra.TradingApp.common.stock.repository.StockRepository;
import com.Umbra.TradingApp.common.transaction.enums.TransactionType;
import com.Umbra.TradingApp.common.transaction.service.TransactionService;
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import com.Umbra.TradingApp.common.wallet.Exception.InsufficientFundsException;
import com.Umbra.TradingApp.common.wallet.Exception.WalletNotFoundException;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import com.Umbra.TradingApp.common.wallet.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CurrentUserService currentUserService;
    private final StockRepository stockRepository;
    private final OrderRepository orderRepository;
    private final WalletRepository walletRepository;
    private final HoldingsRepository holdingsRepository;
    private final TransactionService transactionService;

    public List<OrderResponse> getOrderForUser(){

        UserEntity currentUser = currentUserService.getCurrentUser();

        List<OrderEntity> orderLists = orderRepository.findByUserIdOrderByCreatedATDesc(currentUser.getId());

        return orderLists.stream()
                .map(orderList -> OrderResponse.builder()
                        .orderID(String.valueOf(orderList.getId()))
                        .symbol(orderList.getStock().getSymbol())
                        .quantity(orderList.getQuantity())
                        .price(orderList.getRequestedPrice())
                        .orderType(orderList.getOrderType())
                        .status(orderList.getStatus())
                        .build()
                ).toList();

    }

    @Transactional
    public OrderResponse placeBuyOrder(OrderRequest request){

        UserEntity user = currentUserService.getCurrentUser();

        StockEntity stock = stockRepository.findBySymbol(request.getSymbol()).orElseThrow(() ->
                new StockNotFoundException("No such Stock Exists")
        );

        if(stock.getCurrentPrice().compareTo(request.getPrice()) != 0){
            throw new StockPriceChangedException("Price has changed");
        }

        BigDecimal totalcost = request.getPrice().multiply(request.getQuantity());

        WalletEntity userWallet = walletRepository.findByUserId(user.getId()).orElseThrow(() ->
                 new WalletNotFoundException("Wallet not found")
        );

        if(userWallet.getBalance().compareTo(totalcost) < 0){
            throw new InsufficientFundsException("Not Enough Balance in Wallet");
        }

        OrderEntity order = OrderEntity.builder()
                .user(user)
                .stock(stock)
                .quantity(request.getQuantity())
                .requestedPrice(request.getPrice())
                .orderType(OrderTypes.BUY)
                .status(StatusTypes.OPEN)
                .build();

        OrderEntity savedOrder = orderRepository.save(order);

        userWallet.setBalance(userWallet.getBalance().subtract(totalcost));

        walletRepository.save(userWallet);

        transactionService.createTransaction(userWallet,totalcost, TransactionType.BUY);

        Optional<HoldingsEntity> existingHoldings = holdingsRepository.findByUserIdAndStockId(user.getId(),stock.getId());

        if(existingHoldings.isPresent()){
            HoldingsEntity holdings = existingHoldings.get();

            holdings.setQuantity(holdings.getQuantity().add(request.getQuantity()));

            holdingsRepository.save(holdings);
        }
        else{

            HoldingsEntity holdings =   HoldingsEntity.builder()
                    .user(user)
                    .stock(stock)
                    .quantity(request.getQuantity())
                    .build();

            holdingsRepository.save(holdings);
        }

        savedOrder.setStatus(StatusTypes.FILLED);
        orderRepository.save(savedOrder);


        return OrderResponse.builder()
                .orderID(savedOrder.getId().toString())
                .symbol(stock.getSymbol())
                .quantity(savedOrder.getQuantity())
                .price(savedOrder.getRequestedPrice())
                .orderType(savedOrder.getOrderType())
                .status(savedOrder.getStatus())
                .build();

    }


    @Transactional
    public OrderResponse placeSellOrder(OrderRequest request){

        UserEntity user = currentUserService.getCurrentUser();

        WalletEntity userWallet = walletRepository.findByUserId(user.getId()).orElseThrow(() ->
            new WalletNotFoundException("Wallet not found")
        );

        StockEntity stock = stockRepository.findBySymbol(request.getSymbol()).orElseThrow(() ->
                new StockNotFoundException("No such Stock Exists")
        );

        HoldingsEntity holdings = holdingsRepository.findByUserIdAndStockId(user.getId(),stock.getId()).orElseThrow(() ->
                new HoldingNotFoundException("You do not own any shares of this stock")
        );

        if(holdings.getQuantity().compareTo(request.getQuantity()) < 0){
            throw new InsufficientStocks("Not enough stocks");
        }

        if(stock.getCurrentPrice().compareTo(request.getPrice()) < 0){

            throw new StockPriceChangedException("Price has changed");
        }

        OrderEntity order = OrderEntity.builder()
                .user(user)
                .stock(stock)
                .quantity(request.getQuantity())
                .requestedPrice(request.getPrice())
                .orderType(OrderTypes.SELL)
                .status(StatusTypes.OPEN)
                .build();

        BigDecimal totalValue = request.getPrice().multiply(request.getPrice());

        BigDecimal remainingHoldings = holdings.getQuantity().subtract(request.getQuantity());

        if(remainingHoldings.compareTo(BigDecimal.ZERO) == 0){
            holdingsRepository.delete(holdings);
        }
        else{
            holdings.setQuantity(remainingHoldings);
            holdingsRepository.save(holdings);
        }

        userWallet.setBalance(userWallet.getBalance().add(totalValue));
        walletRepository.save(userWallet);

        transactionService.createTransaction(userWallet,totalValue,TransactionType.SELL);

        order.setStatus(StatusTypes.FILLED);
        orderRepository.save(order);


        return OrderResponse.builder()
                .orderID(order.getId().toString())
                .symbol(stock.getSymbol())
                .quantity(order.getQuantity())
                .price(order.getRequestedPrice())
                .orderType(order.getOrderType())
                .status(order.getStatus())
                .build();


    }
}
