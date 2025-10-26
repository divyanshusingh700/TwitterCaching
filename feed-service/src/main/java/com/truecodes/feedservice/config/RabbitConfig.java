package com.truecodes.feedservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue tweetPostedQueue() {
        // durable = true means it will survive broker restarts
        return new Queue("tweet.posted", true);
    }

    @Bean
    public DirectExchange tweetExchange() {
        return new DirectExchange("tweet.exchange");
    }

    @Bean
    public Binding tweetPostedBinding(Queue tweetPostedQueue, DirectExchange tweetExchange) {
        return BindingBuilder.bind(tweetPostedQueue).to(tweetExchange).with("tweet.posted");
    }
}

