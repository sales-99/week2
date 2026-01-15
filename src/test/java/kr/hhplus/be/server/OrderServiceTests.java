package kr.hhplus.be.server;

import kr.hhplus.be.server.dataplatform.DataPlatformClient;
import kr.hhplus.be.server.orders.model.Orders;
import kr.hhplus.be.server.orders.repository.OrderRepository;
import kr.hhplus.be.server.product.model.Product;
import kr.hhplus.be.server.product.service.ProductService;
import kr.hhplus.be.server.user.model.User;
import kr.hhplus.be.server.user.service.UserService;
import kr.hhplus.be.server.orders.service.OrderService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTests {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductService productService;

    @Mock
    private UserService userService;

    @Mock
    private DataPlatformClient dataPlatformClient;

    @InjectMocks
    private OrderService orderService;

    @Test
    public void givenValidOrder_whenPlaceOrder_thenOrderIsSaved() {
        // GIVEN
        Long userId = 1L;
        Long productId = 10L;
        Long quantity = 2L;

        Product mockProduct = new Product(productId, "Test", 1000L, 10L);
        User mockUser = new User(userId, "User1", 5000L);

        when(productService.substractStock(productId, quantity))
                .thenReturn(mockProduct);

        when(userService.subtractPoint(userId, mockProduct.getPrice() * quantity))
                .thenReturn(mockUser);
        
        when(dataPlatformClient.sendOrderData(any(Orders.class))).thenReturn(true);

        Orders savedOrder = new Orders(mockUser, mockProduct, quantity);
        when(orderRepository.save(any(Orders.class))).thenReturn(savedOrder);

        // WHEN
        orderService.placeOrder(userId, productId, quantity);

        // THEN
        ArgumentCaptor<Orders> orderCaptor = ArgumentCaptor.forClass(Orders.class);
        verify(orderRepository).save(orderCaptor.capture());

        verify(dataPlatformClient, times(1)).sendOrderData(any(Orders.class));

        Orders order = orderCaptor.getValue();
        assertEquals(mockUser, order.getUser());
        assertEquals(mockProduct, order.getProduct());
        assertEquals(quantity, order.getQuantity());
    }

    @Test
    void givenStockError_whenPlaceOrder_thenExceptionThrown() {
        // GIVEN
        Long userId = 1L;
        Long productId = 10L;

        when(productService.substractStock(productId, 5L))
                .thenThrow(new IllegalArgumentException("Insufficient stock"));

        // WHEN / THEN
        assertThrows(IllegalArgumentException.class, () -> 
            orderService.placeOrder(userId, productId, 5L)
        );

        verify(orderRepository, never()).save(any());
    }
}