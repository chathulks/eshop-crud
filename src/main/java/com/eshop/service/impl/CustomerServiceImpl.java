package com.eshop.service.impl;

import com.eshop.dto.Customer;
import com.eshop.entity.CustomerEntity;
import com.eshop.repository.CustomerRepository;
import com.eshop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository repository;

    @Override
    public boolean newCustomer(Customer customer) {

        ModelMapper modelMapper = new ModelMapper();
        CustomerEntity customerEntity = modelMapper.map(customer,CustomerEntity.class);

        repository.save(customerEntity);

        return true;
    }

    @Override
    public List<Customer> allCustomer() {

        List<CustomerEntity> list = repository.findAll();
        ArrayList<Customer> customerArrayList = new ArrayList<>();

        list.forEach(customerEntity -> customerArrayList.add(new ModelMapper().map(customerEntity,Customer.class)));

        return customerArrayList;
    }

    @Override
    public Customer searchById(Integer id) {

        return new ModelMapper().map(repository.findById(id), Customer.class);

    }

    @Override
    public boolean delteById(Integer id) {

        repository.deleteById(id);
        return true;

    }

}
