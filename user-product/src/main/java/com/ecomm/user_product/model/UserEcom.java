package com.ecomm.user_product.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class UserEcom {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;
    String shopname;
    long userId;
    long phoneNumber;
    String address;

}