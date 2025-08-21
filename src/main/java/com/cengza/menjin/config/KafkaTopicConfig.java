package com.cengza.menjin.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    @Bean
    public NewTopic deviceEvents() {
        return TopicBuilder.name("device-events")
                .partitions(3)           // 本地建议 3
                .replicas(1)             // 单机 1 副本
                .build();
    }
}
