package com.backend.Service.IMPL;

import com.backend.DTO.CustomerRequest;
import com.backend.DTO.CustomerResponse;
import com.backend.Entity.Customer;
import com.backend.Exception.ResourceNotFoundException;
import com.backend.Repository.CustomerRepo;
import com.backend.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceIMPL implements CustomerService {

    private final CustomerRepo customerRepo;

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) throws ResourceNotFoundException {
        return customerRepo.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Customer not found")
        );
    }

    @Override
    public CustomerResponse createCustomer(CustomerRequest customer) {
        Customer newCustomer = Customer.builder()
                .name(customer.getName())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .phone(customer.getPhone())
                .build();
        newCustomer = customerRepo.save(newCustomer);

        return buildCustomerResponse(newCustomer);
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest customerDetails) throws ResourceNotFoundException {
        Customer customer = getCustomerById(id);
        customer.setName(customerDetails.getName());
        customer.setEmail(customerDetails.getEmail());
        customer.setAddress(customerDetails.getAddress());
        customer.setPhone(customerDetails.getPhone());

        customer = customerRepo.save(customer);

        return buildCustomerResponse(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        if (customerRepo.existsById(id)) {
            customerRepo.deleteById(id);
        }
        else throw new RuntimeException("Customer not found");
    }

    public static CustomerResponse buildCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .name(customer.getName())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .phone(customer.getPhone())
                .build();
    }
}
