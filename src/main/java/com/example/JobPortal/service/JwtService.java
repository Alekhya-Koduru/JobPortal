package com.example.JobPortal.service;

import java.util.Date;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Jwts;
@Service
public class JwtService {

	private final String SECRET_KEY =
	        "JobPortalSecretKeyForJWTAuthentication2026Secure";

    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
                )
                .signWith(
                	    Keys.hmacShaKeyFor(SECRET_KEY.getBytes())
                	)
                .compact();
    }
    public String extractEmail(String token) {

        return Jwts.parser()
                .verifyWith(
                        io.jsonwebtoken.security.Keys.hmacShaKeyFor(
                                SECRET_KEY.getBytes()
                        )
                )
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}