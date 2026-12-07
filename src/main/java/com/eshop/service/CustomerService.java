package com.eshop.service;

import com.eshop.dto.Customer;

import java.util.List;

public interface CustomerService {

    boolean newCustomer(Customer customer);
    List<Customer> allCustomer();
    Customer searchById(Integer id);
    boolean delteById(Integer id);

}
