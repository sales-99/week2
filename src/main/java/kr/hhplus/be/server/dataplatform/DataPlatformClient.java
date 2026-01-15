package kr.hhplus.be.server.dataplatform;

import kr.hhplus.be.server.orders.model.Orders;

public interface DataPlatformClient {
    boolean sendOrderData(Orders order);
}