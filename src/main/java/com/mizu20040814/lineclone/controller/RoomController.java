package com.mizu20040814.lineclone.controller;

import com.mizu20040814.lineclone.dto.request.CreateRoomRequest;
import com.mizu20040814.lineclone.dto.response.MessageResponse;
import com.mizu20040814.lineclone.dto.response.RoomResponse;
import com.mizu20040814.lineclone.entity.*;
import com.mizu20040814.lineclone.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;
    private final UserService userService;
    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(
            @RequestBody CreateRoomRequest request,
            @AuthenticationPrincipal UUID currentUserId  // JWTから取得
    ) {
        User currentUser = userService.findById(currentUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Room room;

        if(request.getType()==RoomType.DIRECT){
            /* 1対1チャット */
            if(request.getMemberIds().size()!=1){
                throw new RuntimeException("DIRECT room requires exactly 1 member");
            }
            User otherUser = userService.findById(request.getMemberIds().get(0))
                    .orElseThrow(() -> new RuntimeException("Member not found"));
            room = roomService.createDirectRoom(currentUser, otherUser);

        } else{
            /* Group chat */
            if(request.getMemberIds().size()<2){
                throw new RuntimeException("GROUP chat requires more than 2 members");
            }
            List<User> members = request.getMemberIds()
                    .stream()
                    .map(id -> userService.findById(id)
                            .orElseThrow(() -> new RuntimeException("Member not found" + id)))
                    .toList();
            room = roomService.createGroupRoom(request.getName(), currentUser, members);

        }
        return ResponseEntity.ok(RoomResponse.from(room));
    }

    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<MessageResponse>> getMessages(@PathVariable UUID roomId) {
        Room room = roomService.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        List<MessageResponse> messages = messageService.getMessageByRoom(room)
                .stream()
                .map(MessageResponse::from)
                .toList();

        return ResponseEntity.ok(messages);
    }
}