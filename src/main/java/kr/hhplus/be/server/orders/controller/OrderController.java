package kr.hhplus.be.server.orders.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import kr.hhplus.be.server.orders.service.OrderService;
import kr.hhplus.be.server.orders.model.OrderRequest;

@Tag(name = "주문/결제 API")
@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public String placeOrder(@RequestBody OrderRequest orderRequest) {
        try{
            orderService.placeOrder(orderRequest.getUserId(), orderRequest.getProductId(), orderRequest.getQuantity());
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }   

        return "Order placed successfully";
    }
}