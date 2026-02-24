package com.mizu20040814.lineclone.repository;

import com.mizu20040814.lineclone.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {

}
