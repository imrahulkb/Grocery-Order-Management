package com.grocery.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "grocery_items")
@Getter
@Setter
@NoArgsConstructor
public class GroceryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private String category;

    @PositiveOrZero
    private BigDecimal price;

    @PositiveOrZero
    private Integer quantity;

    @ManyToMany(mappedBy = "groceryItems")
    private List<Order> orders = new ArrayList<>();
}
