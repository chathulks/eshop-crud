package com.eshop.service.impl;

import com.eshop.dto.Customer;
import com.eshop.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceImpl implements CustomerService {
    @Override
    public boolean newCustomer(Customer customer) {
        return false;
    }

    @Override
    public List<Customer> allCustomer() {
        return List.of();
    }

    @Override
    public Customer searchById(Integer id) {
        return null;
    }

    @Override
    public boolean delteById(Integer id) {
        return false;
    }
}
