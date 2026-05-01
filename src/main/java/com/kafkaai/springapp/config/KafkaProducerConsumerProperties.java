package com.kafkaai.springapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public record KafkaProducerConsumerProperties(
        @Value("${app.kafka.topic}") String topic,
        @Value("${app.kafka.group-id}") String groupId) {
}
