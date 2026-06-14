package com.example.servicea;

import brave.sampler.Sampler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ControllerA {
    private static final Logger logger = LoggerFactory.getLogger(ControllerA.class);

    private RestTemplate restTemplate;

    public ControllerA(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Bean
    public Sampler defaultSampler() {
        return Sampler.ALWAYS_SAMPLE;
    }

    @GetMapping(value="/zipkin")
    public String get()
    {
        logger.info("Inside zipkinService 1..");
        try {
            Thread.sleep(1_000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        String response = restTemplate.exchange("http://localhost:8082/zipkin2",
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<String>() {})
                .getBody();
        return "Hi... " + response;
    }
}
