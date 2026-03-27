package com.grocery.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

public class CustomerDto {

    @Getter
    @Setter
    public static class Request {
        @NotBlank
        private String name;

        @Email
        @NotBlank
        private String email;

        private String address;

        private String phone;
    }

    @Getter
    @Setter
    public static class Response {
        private Long id;
        private String name;
        private String email;
        private String address;
        private String phone;
    }
}
