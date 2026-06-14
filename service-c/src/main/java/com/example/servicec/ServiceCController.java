package com.example.servicec;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceCController {

    @GetMapping("/api/c")
    public String handleRequestC() {
        if (Math.random() > 0.5) {
            throw new RuntimeException("Штучна помилка у Сервісі С!");
        }
        return "Відповідь від Сервісу С (Успішно)";
    }
}