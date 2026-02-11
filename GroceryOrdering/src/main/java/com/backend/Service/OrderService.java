package com.backend.Service;

import com.backend.DTO.OrderRequest;
import com.backend.Entity.Order;
import com.backend.Exception.ResourceNotFoundException;

import java.util.List;

public interface OrderService {
    List<Order> getAllOrders();
    Order getOrderById(Long id) throws ResourceNotFoundException;
    Order createOrder(OrderRequest orderRequest) throws ResourceNotFoundException;
    void deleteOrder(Long id);
}
