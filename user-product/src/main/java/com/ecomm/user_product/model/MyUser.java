package com.ecomm.user_product.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyUser {
    int id;
    String username;
    String email;
    String password;
    String usertype;
}
