package com.example.backend.controllers;

import com.example.backend.models.Room;
import com.example.backend.services.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<List<Room>> getRooms() {
        return new ResponseEntity<>(roomService.getRooms(), HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<List<Room>> postRooms(@RequestBody List<Room> rooms) {
        return new ResponseEntity<>(roomService.postRooms(rooms), HttpStatus.OK);
    }

}
