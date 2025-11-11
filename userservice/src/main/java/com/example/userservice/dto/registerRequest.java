package com.example.userservice.dto;


import lombok.Data;

@Data
public class registerRequest {
    private String firstName;
    private String lastName;
    private String Email;
    private String Password;
}
