package com.devon;

import com.devon.service.DeptService;
import com.devon.service.impl.DeptServiceImpl;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.Date;
import java.util.HashMap;

@SpringBootTest
class WebManagementApplicationTests {
    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void contextLoads() {
    }

    @Test
    void JWTTest() {
        HashMap<String, Object> test = new HashMap<>();
        test.put("name", "Devon");
        test.put("gender", "Sissy");

        String devon = Jwts.builder()
                .setClaims(test)
                .signWith(SignatureAlgorithm.HS256, "Devon")
                .setExpiration(new Date(System.currentTimeMillis() * 1000 * 10000 * 1000000))
                .compact();
        System.out.println(devon);
    }

    @Test
    void JWTParse() {
        Claims devon = Jwts.parser()
                .setSigningKey("Devon")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJnZW5kZXIiOiJTaXNzeSIsIm5hbWUiOiJEZXZvbiIsImV4cCI6MzI5NTc4OTg2ODI1OTYzMX0.sH9gSfkLPGzRoIkRB1JviYVt2BhN-jVueG3kY-jrAz0")
                .getBody();
        System.out.println(devon);
    }

    @Test
    void getBeam() {
        System.out.println((DeptServiceImpl) applicationContext.getBean("deptServiceImpl"));
        System.out.println(applicationContext.getBean(DeptService.class));
        System.out.println(applicationContext.getBean("deptServiceImpl", DeptService.class));
    }

}
