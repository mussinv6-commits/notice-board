package com.example.demo.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 테스트용 시크릿 키 (실제 프로덕션에서는 환경변수로 관리해야 함)
    private static final String SECRET = "mySuperSecretKeyForBupyeongStationParkingMallAdminAndUser32Byte!!";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());
    
    // 토큰 만료 시간: 24시간
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    // JWT 토큰 생성
    public String generateToken(Long userId, String name, String userType) {
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .claim("name", name)
                .claim("userType", userType)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // JWT 토큰 파싱 및 검증
    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 토큰 유효성 확인
    public boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
