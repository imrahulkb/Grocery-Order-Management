package com.grocery.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    @Getter
    @Setter
    public static class Request {
        @NotNull
        private Long customerId;

        @NotEmpty
        private List<Long> groceryItemIds;
    }

    @Getter
    @Setter
    public static class Response {
        private Long id;
        private Long customerId;
        private String customerName;
        private List<GroceryItemDto.Response> groceryItems;
        private LocalDateTime orderDate;
        private BigDecimal totalPrice;
    }
}
