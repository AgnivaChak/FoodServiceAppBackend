package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Customer;
import com.food.foodservice.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerService service;

    @Test
    void addCustomer() {
        Customer c = TestDataFactory.customer();
        when(repository.save(any())).thenReturn(c);
        Customer saved = service.addCustomer(c);
        assertThat(saved).isNotNull();
        assertThat(saved.getCustomerName()).isEqualTo(c.getCustomerName());
    }

    @Test
    void getAllCustomers() {
        when(repository.findAll()).thenReturn(List.of(TestDataFactory.customer()));
        List<Customer> all = service.getAllCustomers();
        assertThat(all).hasSizeGreaterThan(0);
    }

    @Test
    void getCustomerById() {
        Customer c = TestDataFactory.customer();
        when(repository.findById(1)).thenReturn(Optional.of(c));
        Customer found = service.getCustomerById(1);
        assertThat(found).isNotNull();
    }
}
