package com.ecom.UserAuthAndCreation.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.ecom.UserAuthAndCreation.model.MyUser;
import com.ecom.UserAuthAndCreation.repository.UserRegisterRepo;

@ExtendWith(MockitoExtension.class)
public class NewUserRegisterServiceTest {

    @InjectMocks
    NewUserRegisterService newuserRegis;
    @Mock
    BCryptPasswordEncoder encoder;
    @Mock
    UserRegisterRepo repository;



    @Test
    @DisplayName("inserting a new user")
    void testAddUser() {
        MyUser user = new MyUser();
        user.setEmail("mockTest@gmail.com");
        user.setPassword("plainPassword");
        
        when(encoder.encode("plainPassword")).thenReturn("encodedPassword");

        when(repository.save(any(MyUser.class))).thenReturn(user);

        ResponseEntity<String> response = newuserRegis.addUser(user);

        verify(encoder).encode("plainPassword");
        verify(repository).save(any(MyUser.class));

        assertEquals("User saved successfully!", response.getBody());
    }
}
