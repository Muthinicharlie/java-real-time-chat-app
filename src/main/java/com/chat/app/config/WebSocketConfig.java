package com.chat.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker /* Message broker is like a middleman, a way of routing messages */

public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
 /* Web socket provides a continous connection between a client and a server */
 /* STOMP gives structure to the messages */
 @Override
 public void registerStompEndpoints(StompEndpointRegistry registry) {
    registry.addEndpoint("/chat")
        .setAllowedOrigins("http://localhost:8080")
        .withSockJS(); /* Defining and adding endpoint */
 }

 @Override
 public void configureMessageBroker(MessageBrokerRegistry registry) {
    registry.enableSimpleBroker("/topic"); // set message broker that handlles messages for topic e.g /topic/chatRoom1
    registry.setApplicationDestinationPrefixes("/app"); // expect message with /app/sendmessage
 }
}
