package com.mizu20040814.lineclone.repository;

import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.RoomMember;
import com.mizu20040814.lineclone.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoomMemberRepository extends JpaRepository<RoomMember, UUID> {

    List<RoomMember> findByUser(User user);

    List<RoomMember> findByRoom(Room room);

    boolean existsByRoomAndUser(Room room, User user);

}
