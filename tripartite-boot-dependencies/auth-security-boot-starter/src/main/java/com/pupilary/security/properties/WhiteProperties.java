package com.pupilary.properties;

import io.jsonwebtoken.security.Keys;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import javax.crypto.SecretKey;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 白名单列表
 */
@Data
@ConfigurationProperties(prefix = "spring.custom.white")
public class WhiteProperties implements Serializable {

    private String secret;

    private List<String> ipaddr;

    public SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

}
