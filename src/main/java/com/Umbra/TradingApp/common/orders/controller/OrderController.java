package com.Umbra.TradingApp.common.orders.controller;


import com.Umbra.TradingApp.common.orders.DTO.OrderRequest;
import com.Umbra.TradingApp.common.orders.DTO.OrderResponse;
import com.Umbra.TradingApp.common.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;


    @GetMapping
    public List<OrderResponse> getCurrentUserOrders(){
        return  orderService.getOrderForUser();
    }

    @PostMapping("/placeBuyOrder")
    public OrderResponse placeBuyOrder(@RequestBody OrderRequest request){

        System.out.println("Controller Hit");
        return orderService.placeBuyOrder(request);
    }

    @PostMapping("/placeSellOrder")
    public OrderResponse placeSellOrder(@RequestBody OrderRequest request){
        return orderService.placeSellOrder(request);
    }


}
