package com.example.product.config;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    /**
     * Topic Exchange를 정의합니다.
     */
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    /**
     * 🟢 DTO 객체를 JSON 문자열로 변환하는 컨버터를 등록합니다.
     * 이 컨버터가 없으면 기본 SimpleMessageConverter가 사용되어 오류가 발생합니다.
     */
    @Bean
    public MessageConverter converter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * RabbitTemplate을 구성하고 위에서 정의한 JSON MessageConverter를 설정합니다.
     */
    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        // JSON 컨버터를 RabbitTemplate에 적용
        rabbitTemplate.setMessageConverter(converter());
        return rabbitTemplate;
    }
}

