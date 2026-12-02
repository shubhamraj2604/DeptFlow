package com.example.DeptFlow.Service;

import java.time.Instant;
import java.util.Date;
import java.util.Objects;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Value;

public class JwtService {
    private final SecretKey secretKey;
    private final long expirationMs;
    
    public JwtService(@Value("${jwt.secret}") String base64Secret, @Value("${jwt.expiration}") long expirationMs) {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(base64Secret));
        this.expirationMs = expirationMs;
    }


    public String generateToken(String userName){
        Instant now = Instant.now();

        return Jwts.builder().subject(userName)
               .issuedAt(Date.from(now))
               .expiration(Date.from(now.plusMillis(expirationMs)))
               .signWith(secretKey)
               .compact();
    }

    public boolean isTokenValid(String token , String expectedUserName){
            try {
            Claims claims = parseClaims(token);
            Date expiration = claims.getExpiration();

            /*
            
               getSubject() -> username
               getExpiration() -> gets Expiration time and converts it in java date and time
            */
            return Objects.equals(expectedUserName, claims.getSubject())
                    && expiration != null
                    && expiration.after(new Date());
        } catch (JwtException | IllegalArgumentException exception) {
            return false;
        }
    }

        private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
