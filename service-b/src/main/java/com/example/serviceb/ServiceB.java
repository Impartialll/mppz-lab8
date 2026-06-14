package com.example.serviceb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Random;

@Service
public class ServiceB {

    @Autowired
    RestTemplate restTemplate;

    public void doSmth() {
        Random random = new Random();
        if (random.nextBoolean()) {
            try {
                Thread.sleep(1_000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        } else {
            restTemplate.exchange("https://jsonplaceholder.typicode.com/todos/1",
                            HttpMethod.GET,
                            null,
                            new ParameterizedTypeReference<String>() {})
                    .getBody();
        }
    }
}
