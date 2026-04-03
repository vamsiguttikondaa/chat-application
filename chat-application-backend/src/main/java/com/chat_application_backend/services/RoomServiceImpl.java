package com.chat_application_backend.services;

import com.chat_application_backend.entities.Room;
import com.chat_application_backend.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomServiceImpl implements RoomService{
    @Autowired
    private RoomRepository repo;
    @Override
    public Room createRoom(Room room) {

        return repo.save(room);
    }
}
