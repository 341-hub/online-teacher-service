package com.hncu.onlineteach;

import com.hncu.onlineteach.tools.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class JWTToolsTest {

    @Autowired
    JwtUtils jwtUtils;

    @Test
    void testParse() {
        java.util.Map<String, Object> claims = new java.util.HashMap<>();
        claims.put("roles", java.util.List.of(
                java.util.Map.of("authority", "ROLE_admin"),
                java.util.Map.of("authority", "audit"),
                java.util.Map.of("authority", "comments"),
                java.util.Map.of("authority", "course"),
                java.util.Map.of("authority", "media"),
                java.util.Map.of("authority", "order")
        ));
        
        String token = jwtUtils.generateToken("zhangsan", claims);
        boolean b = jwtUtils.validateToken(token);

        log.info("flag:{}",b);

       String username = jwtUtils.getUsernameFromToken(token);

       log.info("username:{}",username);

        Claims claimsFromToken =
                jwtUtils.getClaimsFromToken(token);

        log.info("claims:{}",claimsFromToken);

    }
}
