package com.example.userservice.dto;

import com.example.userservice.model.UserRole;
import lombok.Data;


@Data
public class userResponse {
    private int Id;
    private String firstName;
    private String lastName;
    private String Email;
    private String Password;
    private UserRole Role;
}
