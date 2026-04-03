package com.chat_application_backend.services;

import com.chat_application_backend.entities.Room;
import org.springframework.stereotype.Service;


public interface RoomService {
    public Room createRoom(Room room);
}
