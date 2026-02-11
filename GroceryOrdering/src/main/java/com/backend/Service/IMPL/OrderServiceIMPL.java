package com.backend.Service.IMPL;

import com.backend.DTO.OrderRequest;
import com.backend.Entity.Customer;
import com.backend.Entity.Order;
import com.backend.Entity.Product;
import com.backend.Exception.ResourceNotFoundException;
import com.backend.Repository.CustomerRepo;
import com.backend.Repository.OrderRepo;
import com.backend.Repository.ProductRepo;
import com.backend.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceIMPL implements OrderService {

    private final OrderRepo orderRepo;
    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;

    @Override
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    @Override
    public Order getOrderById(Long id) throws ResourceNotFoundException {
        return orderRepo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Order not found")
        );
    }

    @Override
    public Order createOrder(OrderRequest orderRequest) throws ResourceNotFoundException {
        Customer customer = customerRepo.findById(orderRequest.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + orderRequest.getCustomerId()));
        List<Product> products = productRepo.findAllById(orderRequest.getProductIds());

        if (products.size() != orderRequest.getProductIds().size()) {
            throw new ResourceNotFoundException("One or more products not found");
        }

        double totalPrice = products.stream().map(Product::getPrice)
                .reduce(0.0 , Double::sum);

        Order order = new Order();

        order.setCustomer(customer);
        order.setProducts(products);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(totalPrice);

        return orderRepo.save(order);
    }

    @Override
    public void deleteOrder(Long id) {
        if (orderRepo.existsById(id)) {
            orderRepo.deleteById(id);
        }
        else throw new RuntimeException("Order not found");
    }
}
