package com.example.SavingScheme.Service;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import com.example.SavingScheme.Model.Customer;
import com.example.SavingScheme.Repository.CustomerRepository;   


import java.util.Optional;
@Service    
public class CustomerService {
    @Autowired
   private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(Customer customer) {
        // You can add additional validation or processing here
        return customerRepository.save(customer);
    }

    public Optional<Customer> loginCustomer(String email, String phone) {
        return customerRepository.findByEmailAndPhone(email, phone);
    }
}   

