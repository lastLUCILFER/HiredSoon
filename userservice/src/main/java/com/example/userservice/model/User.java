package com.example.userservice.model;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name="users")
@Data
public class User{

   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    private String firstName;
    private String lastName;


    @Column(unique = true ,nullable = false )
    private String email;

    @Column(nullable = false )
    private String Password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false )
    private UserRole  Role;

    public User(){};
    public User(String firstName, String lastName, String Email, String Password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = Email;
        this.Password = Password;
        this.Role=UserRole.USER;
    }
}
