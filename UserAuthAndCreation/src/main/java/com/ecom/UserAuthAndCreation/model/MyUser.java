package com.ecom.UserAuthAndCreation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "ecommuser")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyUser {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;
    @NotBlank(message = "username cannot be blank")
    String username;
    @Email(message = "invalid email format")
    String email;
    @NotBlank(message = "password cannot be blank")
    String password;
    @NotBlank(message = "usertype cannot be blank")
    String usertype;
}
