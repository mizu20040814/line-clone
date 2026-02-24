package com.mizu20040814.lineclone.controller;

import com.mizu20040814.lineclone.dto.request.CreateRoomRequest;
import com.mizu20040814.lineclone.dto.response.MessageResponse;
import com.mizu20040814.lineclone.dto.response.RoomResponse;
import com.mizu20040814.lineclone.entity.Message;
import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.User;
import com.mizu20040814.lineclone.service.MessageService;
import com.mizu20040814.lineclone.service.RoomService;
import com.mizu20040814.lineclone.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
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

    /* Room Create */
    /* TODO: JWT認証後はcurrentUserIdをJWTから取得 */
    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(
            @RequestBody CreateRoomRequest request,
            @RequestHeader("X-User-Id")UUID currentUserId /* 仮実装 */
            ){
        User currentUser = userService.findById(currentUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        User otherUser = userService.findById(request.getMemberId())
                .orElseThrow(() -> new RuntimeException("Member not found"));
        Room room = roomService.createDirectRoom(currentUser,otherUser);
        return ResponseEntity.ok(RoomResponse.from(room));
    }

    /* get message history*/
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<MessageResponse>> getMessages(@PathVariable UUID roomId){
        Room room = roomService.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        List<MessageResponse> messages = messageService.getMessageByRoom(room)
                .stream()
                .map(MessageResponse::from)
                .toList();
        return ResponseEntity.ok(messages);
    }

}
