package com.ecom.UserAuthAndCreation.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecom.UserAuthAndCreation.model.MyUser;
import com.ecom.UserAuthAndCreation.repository.UserRegisterRepo;

@Service
public class NewUserRegisterService {

    @Autowired
    private UserRegisterRepo repository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public ResponseEntity<String> addUser(MyUser user) {
        try {
            user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
            repository.save(user);
            return ResponseEntity.ok("User saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Something went wrong");
        }
    }

    public Integer getId(String email) {
        MyUser existingUser = repository.findByEmail(email);
        if (existingUser != null) {
            return existingUser.getId();
        } else {
            throw new RuntimeException("User with email " + email + " not found.");
        }
    }


    public Optional<MyUser>getUser(int id) {
        return repository.findById(id);
    }
}
