package com.example.demo.Utility;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JWT {
    private static final SecretKey KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 28 days in milliseconds
    private static final long EXPIRATION_TIME = 28L * 24 * 60 * 60 * 1000;

    private static final String USER_ROLE = "USER";

    private JWT() {}

    public static String generateToken(int userId, String email) {
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("email", email)
                .claim("role", USER_ROLE)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY)
                .compact();
    }

    public static boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(KEY)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
