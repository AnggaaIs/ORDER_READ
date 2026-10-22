package com.angga.order_read.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

  public static final String ORDER_READ_QUEUE = "order.read.queue";

  @Bean
  public Queue orderReadQueue() {
    return new Queue(ORDER_READ_QUEUE, true);
  }
}