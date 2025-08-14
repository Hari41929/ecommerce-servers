package com.ecomm.user_product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.user_product.FeignInterface.AuthInterface;
import com.ecomm.user_product.model.MyUser;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private AuthInterface authService;

   
    @GetMapping("/id")
    public ResponseEntity<?> getUserId(@RequestParam("token") String token) {
        try {

            int userId = authService.userId(token);
            return ResponseEntity.ok().body(
                String.format("User ID is %d", userId)
            );

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to fetch user ID from Auth Service");
        }
    }


    @GetMapping("/user")
    public MyUser getUser(@RequestParam("token") String token) {
        return authService.getUser(token);
    }
    


    @GetMapping("/getcont")
    public ResponseEntity<String> getContent() {
        return ResponseEntity.ok("Hello, World!");
    }
}
