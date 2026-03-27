package com.food.foodservice.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class OrdersCouponsId implements Serializable {

    private int orderId;
    private int couponId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrdersCouponsId)) return false;
        OrdersCouponsId that = (OrdersCouponsId) o;
        return orderId == that.orderId &&
               couponId == that.couponId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, couponId);
    }
}