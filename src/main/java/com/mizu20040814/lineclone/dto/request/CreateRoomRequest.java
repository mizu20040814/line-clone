package com.mizu20040814.lineclone.dto.request;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateRoomRequest {
    private UUID memberId; /* 相手のUserId */
}
