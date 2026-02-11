package com.backend.Repository;

import com.backend.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepo extends JpaRepository<Customer , Long> {
    List<Customer> findByEmail(String email);
}
