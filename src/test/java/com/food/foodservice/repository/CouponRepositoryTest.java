package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Coupon;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;


import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CouponRepositoryTest {

    @Autowired
    private CouponRepository repository;

    @Test
    void saveAndFindByCode() {
        Coupon c = TestDataFactory.coupon();
        c.setCouponId(0);
        Coupon saved = repository.save(c);
        assertThat(saved.getCouponId()).isGreaterThan(0);

        Optional<Coupon> byCode = repository.findByCouponCode(saved.getCouponCode());
        assertThat(byCode).isNotNull();
    }
}
