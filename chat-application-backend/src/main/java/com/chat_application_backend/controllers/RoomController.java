package com.chat_application_backend.controllers;

import com.chat_application_backend.entities.Room;
import com.chat_application_backend.services.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    @Autowired
    private RoomService service;

    @GetMapping()
    public String Test(){
        return "reaching";
    }
    @PostMapping()
    public Room create(@RequestBody  Room room){
        room.setCreatedAt(LocalDateTime.now());
        return service.createRoom(room);
    }
}
