package br.edu.ifms.tadsplayer.playback_service.config; // ajuste o package no catalogue-service

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_TRACK_PLAYED = "track.played.queue";

    @Bean
    public Queue trackPlayedQueue() {
        return new Queue(QUEUE_TRACK_PLAYED, true);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}