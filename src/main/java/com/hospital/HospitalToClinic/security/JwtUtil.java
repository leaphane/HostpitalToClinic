package com.hospital.HospitalToClinic.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Component
public class JwtUtil {

        @Value("${jwt.secret}")
        private String secret;

        @Value("${jwt.expiration-ms}")
        private long expirationMs;

        private Key getSigningKey() {
            return Keys.hmacShaKeyFor(secret.getBytes());
        }

        public String generateToken(String username, String role) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("role", role);

            Date now = new Date();
            Date expiry = new Date(now.getTime() + expirationMs);

            return Jwts.builder()
                    .setClaims(claims)
                    .setSubject(username)
                    .setIssuedAt(now)
                    .setExpiration(expiry)
                    .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                    .compact();
        }

        public Claims extractAllClaims(String token) {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        }

        public String extractUsername(String token) {
            return extractAllClaims(token).getSubject();
        }

        public String extractRole(String token) {
            return (String) extractAllClaims(token).get("role");
        }

        public boolean isTokenExpired(String token) {
            Date expiration = extractAllClaims(token).getExpiration();
            return expiration.before(new Date());
        }

        public boolean isTokenValid(String token) {
            try {
                return !isTokenExpired(token);
            } catch (Exception e) {
                return false;
            }
        }
}

