package kr.hhplus.be.server.orders.service;

import org.springframework.stereotype.Service;

import kr.hhplus.be.server.dataplatform.DataPlatformClient;
import kr.hhplus.be.server.orders.model.Orders;
import kr.hhplus.be.server.orders.repository.OrderRepository;
import kr.hhplus.be.server.product.service.ProductService;
import kr.hhplus.be.server.user.service.UserService;
import kr.hhplus.be.server.user.model.User;
import kr.hhplus.be.server.product.model.Product;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final UserService userService;
    private final DataPlatformClient dataPlatformClient;

    public OrderService(OrderRepository orderRepository, ProductService productService, UserService userService, DataPlatformClient dataPlatformClient) {
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.userService = userService;
        this.dataPlatformClient = dataPlatformClient;
    }
    
    public void placeOrder(Long userId, Long productId, Long quantity) {
        Product product = productService.substractStock(productId, quantity);
        User user = userService.subtractPoint(userId, product.getPrice() * quantity);

        Orders order = new Orders(user, product, quantity);
        Orders savedOrder = orderRepository.save(order);

        try {
            dataPlatformClient.sendOrderData(savedOrder);
        } catch (Exception e) {
            System.out.println("Data Platform 전송 실패: " + e.getMessage());
        }
    }
}