package com.grocery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

public class GroceryItemDto {

    @Getter
    @Setter
    public static class Request {
        @NotBlank
        private String name;

        private String category;

        @PositiveOrZero
        private BigDecimal price;

        @PositiveOrZero
        private Integer quantity;
    }

    @Getter
    @Setter
    public static class Response {
        private Long id;
        private String name;
        private String category;
        private BigDecimal price;
        private Integer quantity;
    }
}
