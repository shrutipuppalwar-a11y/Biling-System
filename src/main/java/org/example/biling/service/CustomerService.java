package org.example.biling.service;

import org.example.biling.model.Customer;

import java.util.List;

public interface CustomerService {
    public Customer addCustomer(Customer customer);
    public Customer updateCustomer(long id, Customer customer);
    public List<Customer> getAllCustomer();
    public Customer getCustomerBYId(long id);
}

