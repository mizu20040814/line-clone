package com.mizu20040814.lineclone.controller;

import com.mizu20040814.lineclone.dto.response.MessageResponse;
import com.mizu20040814.lineclone.entity.Message;
import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.User;
import com.mizu20040814.lineclone.service.MessageService;
import com.mizu20040814.lineclone.service.RoomService;
import com.mizu20040814.lineclone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Map;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageService messageService;
    private final RoomService roomService;
    private final UserService userService;

    @MessageMapping("/chat/{roomId}")
    public void sendMessage(
            @DestinationVariable UUID roomId,
            @Payload Map<String,String> payload,
            @Header("X-User-Id") String userIdHeader /* 仮実装 TODO: 後で実装する */
            ){
        UUID userId = UUID.fromString(userIdHeader);
        String content = payload.get("content");

        /* ルームとユーザー取得 */
        Room room = roomService.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        User sender = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        /* Save message */
        Message message = messageService.saveMessage(room,sender,content);

        /* Send message for subscribers */
        MessageResponse response = MessageResponse.from(message);
        messagingTemplate.convertAndSend("/topic/rooms/" + roomId,response);

    }

}
