package com.mizu20040814.lineclone.repository;

import com.mizu20040814.lineclone.entity.ReadPosition;
import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReadPositionRepository extends JpaRepository<ReadPosition, UUID> {

    Optional<ReadPosition> findByRoomAndUser(Room room, User user);

    List<ReadPosition> findByRoom(Room room);

}
