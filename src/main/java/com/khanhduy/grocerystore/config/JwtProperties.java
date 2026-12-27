package com.khanhduy.grocerystore.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "jwt")
@Getter
@Setter
public class JwtProperties {

    private String signingKey;

    private Long expirationSeconds;

    private Long refreshExpirationSeconds;

    public Long getExpirationMs() {
        return this.expirationSeconds * 1000L;
    }

    public Long getRefreshExpirationMs() {
        return this.refreshExpirationSeconds * 1000L;
    }
}
