package com.food.foodservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Customer;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    
    private final CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(int id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
    }

    public List<Customer> getCustomersByName(String customerName) {
        return customerRepository.findByCustomerName(customerName);
    }


    public List<Customer> getCustomersByPhone(String customerPhone) {
        List<Customer> customers = customerRepository.findByCustomerPhone(customerPhone);
        if (customers == null || customers.isEmpty()) {
            customers = customerRepository.findByCustomerPhoneContaining(customerPhone);
        }

        if (customers == null || customers.isEmpty()) {
            String norm = customerPhone == null ? "" : customerPhone.replaceAll("\\D", "");
            if (!norm.isEmpty()) {
                List<Customer> all = customerRepository.findAll();
                customers = all.stream()
                        .filter(c -> {
                            String p = c.getCustomerPhone();
                            if (p == null) return false;
                            String pn = p.replaceAll("\\D", "");
                            return pn.contains(norm);
                        })
                        .collect(Collectors.toList());
            }
        }

        return customers == null ? List.of() : customers;
    }

    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(int id, Customer updatedCustomer) {
        return customerRepository.findById(id).map(customer -> {
            customer.setCustomerName(updatedCustomer.getCustomerName());
            customer.setCustomerEmail(updatedCustomer.getCustomerEmail());
            customer.setCustomerPhone(updatedCustomer.getCustomerPhone());
            return customerRepository.save(customer);
        }).orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
    }

    // public void deleteCustomer(int id) {
    //     customerRepository.deleteById(id);
    // }
}