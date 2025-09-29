package com.infybuzz.service;

import com.infybuzz.entity.StudentEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class StudentProducer {
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(StudentProducer.class);
    @Autowired
    private NewTopic topic;
  /*  private final KafkaTemplate<String, StudentEvent> kafkaTemplate;

    public StudentProducer(NewTopic topic, KafkaTemplate<String, StudentEvent> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendMessage(StudentEvent studentEvent) {
        logger.info("Producing message: {}", studentEvent);
        Message<StudentEvent> message = MessageBuilder.withPayload(studentEvent)
                .setHeader(KafkaHeaders.TOPIC, topic.name())
                .build();
        kafkaTemplate.send(message);
    }*/
  private final KafkaTemplate<String, String> kafkaTemplate;

    public StudentProducer(NewTopic topic, KafkaTemplate<String, String> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }
    public void sendMessage(String studentEvent) {
        logger.info("Producing message: {}", studentEvent);
        Message<String> message = MessageBuilder.withPayload(studentEvent)
                .setHeader(KafkaHeaders.TOPIC, topic.name())
                .build();
        kafkaTemplate.send(message);
    }
}
