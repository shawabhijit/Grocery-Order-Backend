package com.backend.Service;

import com.backend.DTO.CustomerRequest;
import com.backend.DTO.CustomerResponse;
import com.backend.Entity.Customer;
import com.backend.Exception.ResourceNotFoundException;

import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(Long id) throws ResourceNotFoundException;
    CustomerResponse createCustomer(CustomerRequest customer);
    CustomerResponse updateCustomer(Long id, CustomerRequest customerDetails) throws ResourceNotFoundException;
    void deleteCustomer(Long id);
}
