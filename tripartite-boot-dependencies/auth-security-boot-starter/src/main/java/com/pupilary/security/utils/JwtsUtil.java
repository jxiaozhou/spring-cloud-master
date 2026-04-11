package com.pupilary.security.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;

/**
 *
 */
public class JwtsUtil {

    /**
     * 生成Token
     *
     * @param secret   secret
     * @param userId   userId
     * @param username username
     * @param roles    roles
     * @param tenantId tenantId
     * @return token
     */
    private String generateToken(String secret, Long userId, String username, List<String> roles, String tenantId) {
        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .claims()
                .subject(userId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600000)) //1小时
                .add("username", username)
                .add("roles", roles)
                .add("tenantId", tenantId)
                .and().signWith(key)
                .compact();
    }

    /**
     * 解析Token（网关使用）
     *
     * @param token token
     * @param key   key
     * @return Claims
     */
    private static Claims parseToken(String token, SecretKey key) {
        return Jwts.parser()
                .verifyWith(key)                    // 设置验证签名的密钥（替代 .setSigningKey()）
                .build()                             // 构建不可变、线程安全的解析器实例
                .parseSignedClaims(token)        // 解析并验证签名的 JWT（替代 .parseClaimsJws()）
                .getPayload();                       // 获取 JWT 的载荷部分（替代 .getBody()）
    }

}
