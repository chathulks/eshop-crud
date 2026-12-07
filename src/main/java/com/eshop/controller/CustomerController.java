package com.eshop.controller;

import com.eshop.dto.Customer;
import com.eshop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;

    @PostMapping("/new-customer")
    public boolean newCustomer(@RequestBody Customer customer){
        service.newCustomer(customer);
        return true;
    }

    @GetMapping("/all-customer")
    public List<Customer> allCustomer(){
        return service.allCustomer();
    }

    @GetMapping("/search-by-id/{id}")
    public Customer searchById(@PathVariable Integer id){
        return service.searchById(id);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable Integer id){
        return service.delteById(id);
    }

}
