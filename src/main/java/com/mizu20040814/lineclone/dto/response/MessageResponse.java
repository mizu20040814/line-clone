package com.mizu20040814.lineclone.dto.response;

import com.mizu20040814.lineclone.entity.Message;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class MessageResponse {
    private UUID id;
    private UUID roomId;
    private UUID senderId;
    private String senderName;
    private String content;
    private LocalDateTime createdAt;

    public static MessageResponse from(Message message) {
        MessageResponse res = new MessageResponse();
        res.setId(message.getId());
        res.setRoomId(message.getRoom().getId());
        res.setSenderId(message.getSender().getId());
        res.setSenderName(message.getSender().getUsername());
        res.setContent(message.getContent());
        res.setCreatedAt(message.getCreatedAt());
        return res;
    }
}
