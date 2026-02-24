package com.mizu20040814.lineclone.dto.request;

import com.mizu20040814.lineclone.entity.RoomType;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class CreateRoomRequest {
    private RoomType type;
    private String name;
    private List<UUID> memberIds; /* 相手のUserId */
}
