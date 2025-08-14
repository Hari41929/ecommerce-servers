package com.ecom.UserAuthAndCreation.configs;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenGenerator {

    @Value("${jwt.secret_key}")
    private String secret_key;

    @SuppressWarnings("deprecation")
    public String generate(String email) {
        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                   .setClaims(claims)
                   .setSubject(email)
                   .setIssuedAt(new Date(System.currentTimeMillis()))
                   .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) 
                   .signWith(keyGen(), SignatureAlgorithm.HS256)
                   .compact();
    }

    private Key keyGen() {
        byte[] keyBytes = Decoders.BASE64.decode(secret_key);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String exactEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }


    public <T>T extractClaim(String token,Function<Claims,T> claimsApplier) {
        final Claims myClaims = extractAllClaims(token);
        return claimsApplier.apply(myClaims);
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                    .setSigningKey(keyGen())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    

    private Date extractExpiration(String token) {
      return extractClaim(token, Claims::getExpiration);
    }

    public boolean validate(String token, UserDetails currUser) {
        final String username = exactEmail(token);
        return (username.equals(currUser.getUsername()) && !isTokenExpired(token));
    }
}