// src/main/java/com/example/backend/repositories/RoomRepository.java
package com.example.backend.repositories;

import com.example.backend.models.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, String> {
}
