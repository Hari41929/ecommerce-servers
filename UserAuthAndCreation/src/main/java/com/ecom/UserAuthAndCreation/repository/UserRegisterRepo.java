package com.ecom.UserAuthAndCreation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.UserAuthAndCreation.model.MyUser;

@Repository
public interface UserRegisterRepo extends JpaRepository<MyUser,Integer> {
    MyUser findByEmail(String email);
}
