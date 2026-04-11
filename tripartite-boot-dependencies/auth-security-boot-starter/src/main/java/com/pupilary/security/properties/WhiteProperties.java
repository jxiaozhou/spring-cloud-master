package com.pupilary.security.properties;

import io.jsonwebtoken.security.Keys;
import org.springframework.boot.context.properties.ConfigurationProperties;

import javax.crypto.SecretKey;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 白名单列表
 */
@ConfigurationProperties(prefix = "spring.custom.white")
public class WhiteProperties implements Serializable {

    private String secret;

    private List<String> ipaddr;

    public SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public List<String> getIpaddr() {
        return ipaddr;
    }

    public void setIpaddr(List<String> ipaddr) {
        this.ipaddr = ipaddr;
    }
}
