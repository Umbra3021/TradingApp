package com.Umbra.TradingApp.common.orders.service;

import com.Umbra.TradingApp.common.orders.DTO.BuyOrderRequest;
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
import com.Umbra.TradingApp.common.user.entity.UserEntity;
import com.Umbra.TradingApp.common.wallet.Exception.InsufficientFundsException;
import com.Umbra.TradingApp.common.wallet.Exception.WalletNotFoundException;
import com.Umbra.TradingApp.common.wallet.entity.WalletEntity;
import com.Umbra.TradingApp.common.wallet.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {

    private CurrentUserService currentUserService;
    private StockRepository stockRepository;
    private OrderRepository orderRepository;
    private WalletRepository walletRepository;

    @Transactional
    public OrderResponse placeBuyOrder(BuyOrderRequest request){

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

    }
}
