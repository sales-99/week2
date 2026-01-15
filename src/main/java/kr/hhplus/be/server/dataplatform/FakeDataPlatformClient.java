package kr.hhplus.be.server.dataplatform;

import org.springframework.stereotype.Component;

@Component
public class FakeDataPlatformClient implements DataPlatformClient {
    @Override
    public boolean sendOrderData(kr.hhplus.be.server.orders.model.Orders order) {
        System.out.printf("[Data Platform] 주문 정보 전송 성공: OrderID=%d, UserID=%d, Price=%d", 
                 order.getId(), order.getUser().getId(), order.getProduct().getPrice() * order.getQuantity());

        return true;
    }
}