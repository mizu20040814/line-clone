package com.mizu20040814.lineclone.dto.response;

import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.RoomType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class RoomResponse {
    private UUID id;
    private String name;
    private RoomType type;
    private LocalDateTime createdAt;

    public static RoomResponse from(Room room) {
        RoomResponse res = new RoomResponse();
        res.setId(room.getId());
        res.setName(room.getName());
        res.setType(room.getType());
        res.setCreatedAt(room.getCreatedAt());
        return res;
    }
}
