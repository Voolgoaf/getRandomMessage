package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
public class MessageController {

    private final List<String> messages = List.of(
            "Привет, мир!",
            "Как дела?",
            "Сегодня отличный день!",
            "Spring Boot рулит!",
            "Удачи в программировании!"
    );

    private final Random random = new Random();

    @GetMapping("/random-message")
    public String getRandomMessage() {
        int index = random.nextInt(messages.size());
        return messages.get(index);
    }
}
