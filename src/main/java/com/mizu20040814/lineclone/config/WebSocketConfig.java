package com.mizu20040814.lineclone.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // /topic: 複数人への配信（ルームメッセージ）
        // /queue: 特定ユーザーへの配信（個人通知）
        config.enableSimpleBroker("/topic", "/queue");

        // /app で始まるメッセージはControllerで処理
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // WebSocket接続エンドポイント
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")  // CORS許可（開発用）
                .withSockJS();  // SockJSフォールバック
    }
}
