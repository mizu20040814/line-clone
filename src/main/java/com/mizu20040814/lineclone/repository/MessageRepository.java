package com.mizu20040814.lineclone.repository;

import com.mizu20040814.lineclone.entity.Message;
import com.mizu20040814.lineclone.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {

    List<Message> findByRoomOrderByCreatedAtAsc(Room room);

}
