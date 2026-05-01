package com.kafkaai.springapp.producers;

import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import com.kafkaai.springapp.config.KafkaProducerConsumerProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaStartupRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(KafkaStartupRunner.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaProducerConsumerProperties properties;

    public KafkaStartupRunner(
            KafkaTemplate<String, String> kafkaTemplate,
            KafkaProducerConsumerProperties properties) {
        this.kafkaTemplate = kafkaTemplate;
        this.properties = properties;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        for (int i = 0; i < 5; i++) {
            String payload = "hello-from-spring-" + i;
            boolean sent = false;
            for (int attempt = 1; attempt <= 10 && !sent; attempt++) {
                try {
                    kafkaTemplate.send(properties.topic(), payload).get(10, TimeUnit.SECONDS);
                    log.info("Produced to '{}' -> {}", properties.topic(), payload);
                    sent = true;
                } catch (TimeoutException | ExecutionException timeoutException) {
                    if (attempt == 10) {
                        throw timeoutException;
                    }
                    log.warn("Kafka metadata not ready yet (attempt {}), retrying...", attempt);
                    Thread.sleep(Duration.ofSeconds(2));
                }
            }
        }
    }
}
