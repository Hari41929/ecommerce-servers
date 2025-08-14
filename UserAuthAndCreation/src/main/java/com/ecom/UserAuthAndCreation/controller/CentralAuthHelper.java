package com.ecom.UserAuthAndCreation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.UserAuthAndCreation.configs.JwtTokenGenerator;
import com.ecom.UserAuthAndCreation.model.AuthResponse;

@RestController
@RequestMapping("/authenticating")
public class CentralAuthHelper {

    @Autowired
    private JwtTokenGenerator jgen;

    @Autowired
    private UserDetailsService userDetailsService;

    @GetMapping("/me")
    public ResponseEntity<AuthResponse> validateToken(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {

        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.ok(
                        new AuthResponse(false, null, null)
                );
            }

            String token = authHeader.substring(7);

            String email = jgen.exactEmail(token);
            if (email == null) {
                return ResponseEntity.ok(
                        new AuthResponse(false, null, null)
                );
            }

            // Load user from DB
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

            // Validate token against loaded user
            if (!jgen.validate(token, userDetails)) {
                return ResponseEntity.ok(
                        new AuthResponse(false, null, null)
                );
            }

            // Extract role (assuming it's in JWT claims)
            String role = userDetails.getAuthorities().toString();

            System.out.println("gone there "+role);
            return ResponseEntity.ok(
                    new AuthResponse(true, email, role)
            );

        } catch (Exception e) {
            return ResponseEntity.ok(
                    new AuthResponse(false, null, null)
            );
        }
    }
}
