package com.example.Fitness.Tracker.securityConfig;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtils {
    private static final String SECRET =
            "my-super-secret-key-my-super-secret-key";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
    public String generateToken(String id, String role) {
        Instant instant = Instant.now();
        Date date = Date.from(instant);
        Date expiry = Date.from(
                Instant.now().plusSeconds(15 * 60)
        );

        return Jwts.builder()
                .setSubject(id)
                .claim("roles", List.of(role))
                .setIssuedAt(date)
                .setExpiration(expiry)
                .signWith(key,SignatureAlgorithm.HS256)
                .compact();
    }
    public String getJwtFromHeader(HttpServletRequest request){
        String bearerToken = request.getHeader("Authorization");
        if(bearerToken != null&&bearerToken.startsWith("Bearer ")){
            String token  = bearerToken.substring(7);
            return token;
        }
        return null;
    }
    public boolean validJwtToken(String jwt){
        try{
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJwt(jwt);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public String getUserNameFromJwt(String jwt) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        return claims.getSubject();
    }
}
