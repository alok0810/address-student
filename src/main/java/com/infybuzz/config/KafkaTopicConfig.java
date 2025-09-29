package com.infybuzz.config;

import com.infybuzz.entity.StudentEvent;
import com.infybuzz.service.StudentProducer;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class KafkaTopicConfig {
    @Value("${spring.kafka.topic.name}")
    private String topicName;

    @Bean
    public NewTopic topic()
    {
        return TopicBuilder.name(topicName)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public StudentProducer studentProducer(NewTopic topic, KafkaTemplate<String, String> kafkaTemplate) {
        return new StudentProducer(topic, kafkaTemplate);
    }
}
