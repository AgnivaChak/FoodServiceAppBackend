package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class DeliveryAddressRepositoryTest {

    @Autowired
    private DeliveryAddressRepository repository;

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void saveAndFindByCustomer() {
        DeliveryAddress a = TestDataFactory.address();
        a.setAddressId(0);
        Customer c = TestDataFactory.customer();
        c.setCustomerId(0);
        Customer savedCustomer = customerRepository.save(c);
        a.setCustomer(savedCustomer);

        DeliveryAddress saved = repository.save(a);
        assertThat(saved.getAddressId()).isGreaterThan(0);

        List<DeliveryAddress> byCity = repository.findByCity(saved.getCity());
        assertThat(byCity).isNotEmpty();
    }
}
