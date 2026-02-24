package com.mizu20040814.lineclone.service;

import com.mizu20040814.lineclone.entity.Room;
import com.mizu20040814.lineclone.entity.RoomMember;
import com.mizu20040814.lineclone.entity.RoomType;
import com.mizu20040814.lineclone.entity.User;
import com.mizu20040814.lineclone.repository.RoomMemberRepository;
import com.mizu20040814.lineclone.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomMemberRepository roomMemberRepository;

    @Transactional
    public Room createDirectRoom(User user1,User user2){

        Room newRoom = new Room();
        newRoom.setType(RoomType.DIRECT);
        newRoom.setName(null);  /* NOTE: 1対1はRoomNameはNull */
        Room savedRoom = roomRepository.save(newRoom);

        addMember(savedRoom,user1);
        addMember(savedRoom,user2);

        return savedRoom;

    }

    @Transactional
    public Room createGroupRoom(String name,User creator,List<User> members){
        Room newRoom = new Room();
        newRoom.setType(RoomType.GROUP);
        newRoom.setName(name);
        Room savedRoom = roomRepository.save(newRoom);

        addMember(savedRoom,creator);

        for(User member:members){
            addMember(savedRoom,member);
        }

        return savedRoom;
    }

    private void addMember(Room room,User user){

        RoomMember member = new RoomMember();
        member.setRoom(room);
        member.setUser(user);
        roomMemberRepository.save(member);

    }

    public Optional<Room> findById(UUID id){
        return roomRepository.findById(id);
    }

    public List<RoomMember> getRoomsByUser(User user){
        return roomMemberRepository.findByUser(user);
    }

    public List<RoomMember> getUsersByRoom(Room room){
        return roomMemberRepository.findByRoom(room);
    }

}
