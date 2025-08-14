package com.ecom.UserAuthAndCreation.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecom.UserAuthAndCreation.model.MyUser;
import com.ecom.UserAuthAndCreation.repository.UserRegisterRepo;

@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    private UserRegisterRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       MyUser currUser = repo.findByEmail(username);

       if (currUser == null) {
            System.out.println("Email ID not Found");
            throw new UsernameNotFoundException("Not Found");
       }

       return new UserPrinciple(currUser);
    }
    
}
