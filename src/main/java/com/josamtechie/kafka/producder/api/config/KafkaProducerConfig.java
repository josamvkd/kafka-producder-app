package com.josamtechie.kafka.producder.api.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaProducerConfig
{
    @Bean
    public NewTopic createTopic()
    {
        return new NewTopic("josamtechie-demo3",5, (short) 1);
    }
}
