package com.eshop.controller;

import com.eshop.dto.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/customer")
public class CustomerController {

    @PostMapping("/new-customer")
    public boolean newCustomer(@RequestBody Customer customer){
        return false;
    }

    @GetMapping("/all-customer")
    public List<Customer> allCustomer(){
        return new ArrayList<>();
    }

    @GetMapping("/search-by-id/{id}")
    public Customer searchById(@PathVariable Integer id){
        return new Customer();
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable Integer id){
        return false;
    }

}
