package com.example.spring_http.clients;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface TestClient {

    @GetExchange("/get")
    String get();

    @GetExchange("/status/500")
    String alwaysFails();

    @GetExchange("/delay/3")
    String slowResponse();
}
