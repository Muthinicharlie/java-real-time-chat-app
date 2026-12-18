package com.chat.app.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import com.chat.app.model.ChatMessage;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ChatController {
    // Handles all incoming messages coming from the frontend

    /* Handle Messages */
    @MessageMapping("/sendMessage") //Maps web socket messages to the destination
    @SendTo("/topic/messages")
    /* Return Type of chatmessage */
    public ChatMessage sendMessage(ChatMessage message) {
        return message;
    }

    @GetMapping("chat")
    public String chat() {
        return "chat";
    }
    
}
