package com.example.httpclientlib;

import com.example.httpclientlib.config.HttpClientAutoConfiguration;
import com.example.httpclientlib.service.HttpClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = HttpClientAutoConfiguration.class)
class HttpClientLibApplicationTests {

    @Autowired
    private HttpClientService httpClientService;

    @Test
    void contextLoads() {
    }

    @Test
    void testGetRequest() {
        ResponseEntity<String> response = httpClientService.getSomething();
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).contains("title");
    }

}
