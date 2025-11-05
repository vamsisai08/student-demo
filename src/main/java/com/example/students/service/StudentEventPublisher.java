package com.example.students.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class StudentEventPublisher {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public StudentEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(@NonNull String topic, @NonNull String key, @NonNull String jsonPayload) {
        if (kafkaTemplate != null) {
            kafkaTemplate.send(topic, key, jsonPayload);
        }
    }
}
