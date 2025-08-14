package com.ecomm.user_product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecomm.user_product.model.UserEcom;


@Repository
public interface UpdateProfile extends JpaRepository<UserEcom,Integer> {
    UserEcom findByUserId(long userId);
}
