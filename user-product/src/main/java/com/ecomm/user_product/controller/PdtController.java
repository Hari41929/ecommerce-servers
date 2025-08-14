package com.ecomm.user_product.controller;

import org.springframework.web.bind.annotation.RestController;
import com.ecomm.user_product.FeignInterface.AuthInterface;
import com.ecomm.user_product.model.PdtEcom;
import com.ecomm.user_product.service.ProductService;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class PdtController {

    @Autowired
    private ProductService pdtServ;

    @Autowired
    private AuthInterface authInterface;

    /**
     * Save a new product for the authenticated user.
     */
    @PostMapping("/product")
    public ResponseEntity<?> savePdt(
            @RequestBody PdtEcom pdt,
            @RequestHeader("Authorization") String authorizationHeader) {

        // Extract token from "Bearer <token>"
        String token = extractToken(authorizationHeader);

        // Get user ID from Auth service
        int userId = authInterface.userId(token);

        // Set userId on product
        pdt.setUserId((long) userId);
        pdt.setCreatedAt(LocalDateTime.now());

        // Save product and return response
        return pdtServ.savePdt(pdt);
    }

    @GetMapping("/product")
    public ResponseEntity<List<PdtEcom>> getProductsByUser(
            @RequestHeader("Authorization") String authorizationHeader) {

        // Extract token from "Bearer <token>"
        String token = extractToken(authorizationHeader);

        // Get user ID from Auth service
        int userId = authInterface.userId(token);

        // Fetch products by user ID
        List<PdtEcom> products = pdtServ.getPdtByuserId((long) userId);

        return ResponseEntity.ok(products);
    }

    private String extractToken(String authorizationHeader) {
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.substring(7).trim();
        }
        throw new IllegalArgumentException("Invalid Authorization header format");
    }

    @DeleteMapping("/product")
    public ResponseEntity<?> deletePdt(int id) {

        return pdtServ.deletepdt(id);
    }

    @GetMapping("/allproduct")
    public ResponseEntity<?> allprdt() {
        return pdtServ.getAllproducts();
    }
    
}
