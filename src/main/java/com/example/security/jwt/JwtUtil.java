package com.example.security.jwt;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.example.model.AppUser;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;

@Service
public class JwtUtil {

    private final String signingKeyString="4d6f68616d6d65645f67656e6172617465546f6b656e31393032";
    private  final long expirationMs=3600000;

    public String JwtGenerator(Map<String, Object> claims, String username) {
        return Jwts.builder()
                .addClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(signingKey())
                .compact();
    }
    public String JwtGenerator( String username) {
        return JwtGenerator(new HashMap<>(), username);
    }

    private Key signingKey() {
        byte[] signature = Decoders.BASE64.decode(signingKeyString);
        return Keys.hmacShaKeyFor(signature);
    }
    public <T> T getAllClaimsFromToken(String token,Function<Claims,T> claimsFunction) {
        Claims claims=Jwts.parserBuilder()
                .setSigningKey(signingKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return  claimsFunction.apply(claims);
    }
    public String getUsernameFromToken(String token) {
        return getAllClaimsFromToken(token, Claims::getSubject);
    }
    public Date getExpirationDateFromToken(String token) {
        return getAllClaimsFromToken(token, Claims::getExpiration);
    }
    public boolean isTokenExpired(String token) {
        return getExpirationDateFromToken(token).before(new Date());
    }
    public boolean validateToken(String token, UserDetails appUser) {
        String username = getUsernameFromToken(token);
        return (username.equals(appUser.getUsername()) && !isTokenExpired(token));
    }

}
