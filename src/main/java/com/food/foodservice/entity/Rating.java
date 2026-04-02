package com.food.foodservice.entity;
//Update version 2/4
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "ratings")
@Getter
@Setter
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ratingId;

    @Min(1)
    @Max(5)
    @NotNull
    private Integer rating;

    @NotBlank
    private String review;

    @Column(name = "restaurant_id")
    @NotNull    
    @Positive(message = "Restaurant ID must be a positive number")
    private Integer restaurantId;

    @Column(name = "order_id")
    @NotNull
    @Positive(message = "Order ID must be a positive number")
    private Integer orderId;

    @ManyToOne
    @JoinColumn(name = "restaurant_id", insertable = false, updatable = false)
    @JsonIgnore
    private Restaurant restaurant;

    @ManyToOne
    @JoinColumn(name = "order_id", insertable = false, updatable = false)
    @JsonIgnore
    private Order order;
}
