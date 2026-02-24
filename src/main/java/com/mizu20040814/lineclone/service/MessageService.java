package com.mizu20040814.lineclone.service;

import com.mizu20040814.lineclone.entity.Message;
import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.User;
import com.mizu20040814.lineclone.repository.MessageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;

    @Transactional
    public Message saveMessage(Room room, User sender, String content){

        Message message = new Message();
        message.setRoom(room);
        message.setSender(sender);
        message.setContent(content);

        return messageRepository.save(message);

    }

    public List<Message> getMessageByRoom(Room room){
        return messageRepository.findByRoomOrderByCreatedAtAsc(room);
    }

}
