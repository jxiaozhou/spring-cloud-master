package com.pupilary.core;

import com.pupilary.security.properties.WhiteProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.apache.hc.core5.http.HttpHeaders;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

/**
 *
 */
@Component
@AllArgsConstructor
@EnableConfigurationProperties(WhiteProperties.class)
public class AuthenticationGlobalFilter implements GlobalFilter, Ordered {

    private final WhiteProperties whiteProperties;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    /**
     * @param exchange exchange
     * @param chain    chain
     * @return Mono<Void>
     */
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 1.白名单放行
        if (isWhitelisted(path)) {
            return chain.filter(exchange);
        }

        // 2.获取token
        String token = extractToken(request);
        if (token == null) {
            return unauthorized(exchange, "Missing authentication token");
        }

        // 3. 校验Token并提取用户信息
        Claims claims;
        try {
            claims = parseToken(token);
        } catch (Exception e) {
            return unauthorized(exchange, "Invalid token: " + e.getMessage());
        }

        // 4. 检查Token是否过期
        if (claims.getExpiration().getTime() < System.currentTimeMillis()) {
            return unauthorized(exchange, "Token expired");
        }
        // 安全地获取 roles 列表
        List<String> roles = ((List<?>) claims.get("roles")).stream()
                .map(Object::toString)
                .collect(Collectors.toList());
        // 5. 将用户信息透传给下游服务（通过请求头）
        ServerHttpRequest mutatedRequest = request.mutate()
                .header("X-User-Id", claims.getSubject())
                .header("X-User-Name", claims.get("username", String.class))
                .header("X-Roles", String.join(",", roles))
                .header("X-Tenant-Id", claims.get("tenantId", String.class))
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    /**
     * @return order
     */
    @Override
    public int getOrder() {
        // 优先级：越小的值越先执行，建议在NettyRoutingFilter之前
        return -100;
    }

    private boolean isWhitelisted(String path) {
        return whiteProperties.getIpaddr().stream().anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    /**
     * 提取token，或者access_token
     *
     * @param request request
     * @return token
     */
    private String extractToken(ServerHttpRequest request) {
        String bearerToken = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        //支持从Query参数获取（WebSocket等场景）
        return request.getQueryParams().getFirst("access_token");
    }

    /**
     * 认证失败
     *
     * @param exchange exchange
     * @param message  message
     * @return Mono<Void>
     */
    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().add("Content-Type", "application/json");
        String body = String.format("{\"code\":401,\"message\":\"%s\"}", message);
        return response.writeWith(Mono.just(response.bufferFactory().wrap(body.getBytes())));
    }

    // 解析Token（网关使用）
    private Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(whiteProperties.getKey())                    // 设置验证签名的密钥（替代 .setSigningKey()）
                .build()                             // 构建不可变、线程安全的解析器实例
                .parseSignedClaims(token)        // 解析并验证签名的 JWT（替代 .parseClaimsJws()）
                .getPayload();                       // 获取 JWT 的载荷部分（替代 .getBody()）
    }

}
