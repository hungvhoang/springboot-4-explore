package com.example.spring_http;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
public class SpringHttpApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringHttpApplication.class, args);
	}

}
