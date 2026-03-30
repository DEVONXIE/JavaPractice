package com.devon.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class myJWT {
    private static String key = "Devon";
    private static Long expireTime = 1000000L;

    public static String JWTTest(Map<String, Object> claims) {


        String devon = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, key)
                .setExpiration(new Date(System.currentTimeMillis() + expireTime))
                .compact();
        System.out.println(devon);
        return devon;
    }

    public static Claims JWTParse(String string) {
        Claims devon = Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(string)
                .getBody();
        System.out.println(devon);
        return devon;
    }
}
