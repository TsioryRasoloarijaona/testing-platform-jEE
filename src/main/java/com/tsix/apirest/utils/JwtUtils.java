package com.tsix.apirest.utils;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

public class JwtUtils {
    private  static final String SECRET = System.getenv("SECRET");
    private static final long EXPIRATION_TIME = 864_000_000;

    public static String generateToken(Long id , Object idEnterprise) {
        Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .subject(id.toString())
                .claim("enterprise" , idEnterprise.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact() ;
    }
}


