package com.food.foodservice.entity;
//Update version 2/4
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "menuitems")
@Getter
@Setter
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int itemId;

    @NotBlank
    @Size(max = 150)
    private String itemName;

    @Size(max = 500)
    private String itemDescription;
    
    @PositiveOrZero(message = "itemPrice must be zero or positive")
    private double itemPrice;

    @Column(name = "restaurant_id")
    @NotNull
    @Positive(message = "restaurantId must be at least 1")
    private Integer restaurantId;

    @ManyToOne
    @JoinColumn(name = "restaurant_id", insertable = false, updatable = false)
    @JsonIgnore
    private Restaurant restaurant;
}
