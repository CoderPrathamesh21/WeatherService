package com.cp.WeatherService.Utility;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtil {

    final String SECRET = "my-super-secret-key-that-is-long-enough-123654987@#!$";

    final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
    final long EXPIRATION_TIME = 1000*60*60; // 1hour

    public String generateToken(String username) {

//        private final SecretKey key;
//        private final long expirationTime;

//        public JWTUtil(
//                @Value("${jwt.secret}")
//                String secret,
//                @Value("${}")
//                long expirationTime) {
//            this.key = Keys.hmacShaKeyFor(secret.getBytes()); //create signing key
//            this.expirationTime = expirationTime;
//
//        }

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
//        Claims body = Jwts.parser()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJwt(token)
//                .getBody();
//        return body.getSubject();
    }

    private Claims extractClaims(String token) {
        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String username, UserDetails userDetails, String token) {

        //check if username is same as username in userDetails
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}
