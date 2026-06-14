package com.example.serviceb;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ServiceBController {

	private final RestTemplate restTemplate;

	public ServiceBController(RestTemplateBuilder builder) {
		this.restTemplate = builder.build();
	}

	@GetMapping("/zipkin")
	public String routeRequest() {
		double random = Math.random();

		if (random > 0.5) {
			return restTemplate.getForObject("http://localhost:8083/api/c", String.class);
		} else {
			return restTemplate.getForObject("http://localhost:8084/api/d", String.class);
		}
	}
}