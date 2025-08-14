package com.ecom.UserAuthAndCreation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.ecom.UserAuthAndCreation.configs.JwtTokenGenerator;
import com.ecom.UserAuthAndCreation.model.LoginUser;
import com.ecom.UserAuthAndCreation.model.MyUser;
import com.ecom.UserAuthAndCreation.service.NewUserRegisterService;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class NewUserController {

    @Autowired
    private NewUserRegisterService userServ;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtTokenGenerator jGenerator;
    
    @PostMapping("/getId")
    public int userId(@RequestBody String token) {
        String email = jGenerator.exactEmail(token);
        return userServ.getId(email);
    }

    @PostMapping("/getuser")
    public MyUser getUser(@RequestBody String token) {
        String email = jGenerator.exactEmail(token);
        return userServ.getUser(userServ.getId(email)).get();
    }
    

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginUser user) {
        try {
            Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            boolean hasRole = userDetails.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equalsIgnoreCase(user.getUsertype()));

            if (hasRole) {
                String token = jGenerator.generate(user.getEmail());

                return ResponseEntity.ok(Map.of(
                    "message", "Login successful",
                    "token", token,
                    "role", user.getUsertype()
                ));
            } else {
                return ResponseEntity.status(403).body(Map.of(
                    "message", "Access denied: Role mismatch"
                ));
            }

        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of(
                "message", "Invalid email or password"
            ));
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody MyUser user) {
        return userServ.addUser(user);
    }

    @GetMapping("/getcont")
    public String cont() {
        return "hello world";
    }
}
