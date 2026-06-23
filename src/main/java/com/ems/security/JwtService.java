package com.ems.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	 private static final SecretKey SECRET_KEY =
	            Keys.hmacShaKeyFor(
	            "mysecretkeymysecretkeymysecretkey12345".getBytes());

	    public String generateToken(String username) {

	        return Jwts.builder()
	                .subject(username)
	                .issuedAt(new Date())
	                .expiration(
	                    new Date(System.currentTimeMillis() + 1000 * 60 * 60)
	                )
	                .signWith(SECRET_KEY)
	                .compact();
	    }
	    
	    public String extractUsername(String token) {

	        return Jwts.parser()
	                .verifyWith(SECRET_KEY)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload()
	                .getSubject();
	    }

	    public boolean validateToken(String token,
	                                 String username) {

	        String extractedUsername =
	                extractUsername(token);

	        return extractedUsername.equals(username);
	    }
}
