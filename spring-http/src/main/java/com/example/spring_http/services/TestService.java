package com.example.spring_http.services;

import com.example.spring_http.clients.TestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    private TestClient client;

    @Autowired
    public TestService(TestClient client) {
        this.client = client;
    }

    @Retryable(maxRetries = 3, delay = 500, timeout = 800)
    public String fail() {
        System.out.println("calling");
        return client.alwaysFails();
    }

    @Retryable(maxRetries = 3, delay = 500, timeout = 800)
    public String get() {
        return client.get();
    }
}
