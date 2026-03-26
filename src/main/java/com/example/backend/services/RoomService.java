// src/main/java/com/example/backend/services/RoomService.java
package com.example.backend.services;

import com.example.backend.models.Room;
import com.example.backend.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository repository;

    public List<Room> getRooms() {
        return repository.findAll();
    }

    public List<Room> postRooms(List<Room> rooms) {
        return repository.saveAll(rooms);
    }
}
