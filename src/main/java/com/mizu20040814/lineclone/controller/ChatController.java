package com.mizu20040814.lineclone.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @MessageMapping("/chat")        // クライアントから /app/chat に送信
    @SendTo("/topic/messages")      // /topic/messages を購読してる全員に配信
    public String handleMessage(String message) {
        System.out.println("受信: " + message);
        return message;  // そのまま返す（エコー）
    }
}
