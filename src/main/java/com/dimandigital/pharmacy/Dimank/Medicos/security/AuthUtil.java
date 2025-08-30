package com.dimandigital.pharmacy.Dimank.Medicos.security;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Slf4j
@Service
public class AuthUtil {
    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
      return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public  String generateAccessToken(User user){
        return Jwts.builder()
                .setSubject(String.valueOf(user.getUserId()))
                .claim("userId", user.getUserId().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10))
                .signWith(getSecretKey())
                .compact();
    }

    public String generateRefreshToken(User user){
        return Jwts.builder()
                .setSubject(String.valueOf(user.getUserId()))
                .claim("userId", user.getUserId().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 *7))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUserIdFromToken(String token){
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    public  boolean isTokenValid(String token){
        try {
              Jwts.parserBuilder().setSigningKey(getSecretKey()).build().parseClaimsJws(token);
              return true;
        }catch (Exception e){
            log.debug("Token Validation Failed : {}",e.getMessage());
            return false;
        }

    }


}
