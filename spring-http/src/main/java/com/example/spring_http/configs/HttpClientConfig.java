package com.example.spring_http.configs;

import com.example.spring_http.clients.TestClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(
        group = "test",
        types = TestClient.class
)
public class HttpClientConfig {
}
