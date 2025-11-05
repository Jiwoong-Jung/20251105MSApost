package com.example.post.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Category Service와 동일한 Exchange 이름 사용
    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    // 게시글 서비스에서 사용할 Queue 이름
    @Value("${rabbitmq.category.queue}")
    private String queueName;

    // Category Service와 동일한 Routing Key 사용
    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    // --- 1. Exchange 정의 (Producer와 동일) ---
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    // --- 2. Queue 정의 (Consumer에서 사용) ---
    @Bean
    public Queue queue() {
        // durable: true는 RabbitMQ 서버가 재시작되어도 큐가 유지됨을 의미합니다.
        return new Queue(queueName, true);
    }

    // --- 3. Exchange와 Queue Binding ---
    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        // 큐를 Exchange에 라우팅 키를 사용해 바인딩합니다.
        return BindingBuilder.bind(queue).to(exchange).with(routingKey);
    }

    // --- 4. Message Converter (JSON) ---
    @Bean
    public MessageConverter converter() {
        // 메시지 수신 시 JSON -> Java 객체로 변환을 담당합니다.
        return new Jackson2JsonMessageConverter();
    }
}
