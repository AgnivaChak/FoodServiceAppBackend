package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryDriver;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class DeliveryDriverRepositoryTest {

    @Autowired
    private DeliveryDriverRepository repository;

    @Test
    void saveAndFindByNameAndPhone() {
        DeliveryDriver d = TestDataFactory.driver();
        d.setDriverId(0);
        DeliveryDriver saved = repository.save(d);
        assertThat(saved.getDriverId()).isGreaterThan(0);

        List<DeliveryDriver> byName = repository.findByDriverName(saved.getDriverName());
        assertThat(byName).isNotEmpty();

        List<DeliveryDriver> byPhone = repository.findByDriverPhone(saved.getDriverPhone());
        assertThat(byPhone).isNotEmpty();
    }
}
