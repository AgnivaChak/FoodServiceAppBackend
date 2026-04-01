package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository repository;

    @Test
    void saveAndFindByNameAndPhone() {
        Customer c = TestDataFactory.customer();
        c.setCustomerId(0);
        Customer saved = repository.save(c);
        assertThat(saved.getCustomerId()).isGreaterThan(0);

        List<Customer> byName = repository.findByCustomerName(saved.getCustomerName());
        assertThat(byName).isNotEmpty();

        List<Customer> byPhone = repository.findByCustomerPhone(saved.getCustomerPhone());
        assertThat(byPhone).isNotEmpty();
    }
}
