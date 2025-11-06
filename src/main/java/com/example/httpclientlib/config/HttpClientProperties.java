package com.example.httpclientlib.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "myclient")
public class HttpClientProperties {
    private String baseUrl;
    private int timeout;
}
