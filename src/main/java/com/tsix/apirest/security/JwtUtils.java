package com.tsix.apirest.security;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.enterprise.context.ApplicationScoped;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
@ApplicationScoped
public class JwtUtils {
    private  static final String SECRET = System.getenv("SECRET");
    private static final long EXPIRATION_TIME = 864_000_000;
    private final static Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    public static String generateToken(Long id , Object idEnterprise) {

        return Jwts.builder()
                .subject(id.toString())
                .claim("enterprise" , idEnterprise.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact() ;
    }

    public boolean isValid(String token) {
        try {
            Jwts.parser()
                    .verifyWith((SecretKey) key)
                    .build()
                    .parseSignedClaims(token) ;

            return true ;
        } catch (JwtException e) {
            return false ;
        }
    }
}


