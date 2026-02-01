package com.springkafka.cab_book_driver.config;
//configuration for kafka


import com.springkafka.cab_book_driver.Constant.AppConstant;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {


    @Bean
    public NewTopic topic(){
        return TopicBuilder.name(AppConstant.CAB_LOCATION)
                .build();
    }
}
