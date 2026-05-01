package com.kafkaai.springapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class KafkaAiSpringApplication {
    public static void main(String[] args) {
        SpringApplication.run(KafkaAiSpringApplication.class, args);
    }
}
