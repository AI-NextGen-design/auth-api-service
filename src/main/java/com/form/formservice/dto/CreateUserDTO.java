package com.form.formservice.dto;

import lombok.Data;

@Data
public class CreateUserDTO {
    private String name;
    private String email;
    private String city;
    private String state;
    private String password;
}
