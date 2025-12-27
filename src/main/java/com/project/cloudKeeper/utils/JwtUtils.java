package com.project.cloudKeeper.utils;

import com.project.cloudKeeper.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils {

    private String secretKey="lakdnfkjadsfdsnfasnd5685dvadsvdas5";

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }
    public String jwtsToken(User user){
        String token=Jwts.builder().subject(user.getEmail()).claim("userid",user.getId().toString()).signWith(getSecretKey()).expiration(new Date(System.currentTimeMillis()+15*60*1000)).issuedAt(new Date()).compact();
        return token;
    }
    public String getUserNameToken(String token){
       Claims claims= Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token).getPayload();
       return claims.getSubject();
    }
}
