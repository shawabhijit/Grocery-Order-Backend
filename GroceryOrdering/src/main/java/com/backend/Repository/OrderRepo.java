package com.backend.Repository;

import com.backend.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepo extends JpaRepository<Order , Long> {
}
