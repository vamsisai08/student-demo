package com.example.students.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {
     @KafkaListener(topics = "student.events")
    public void onMessage(String message) {
        System.out.println("Consumed: " + message);
    }
}
