package com.hostel.management.controller;

import com.hostel.management.model.Room;
import com.hostel.management.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@CrossOrigin(origins = "http://localhost:3000")  // React app साठी Cross-Origin allowed
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;

    // CREATE new Room
    @PostMapping
    public ResponseEntity<Room> createRoom(@RequestBody Room room) {
        try {
            // RoomNumber uniqueness check
            if (roomRepository.existsByRoomNumber(room.getRoomNumber())) {
                return ResponseEntity.badRequest().body(null);
            }

            room.setOccupied(0);

            Room savedRoom = roomRepository.save(room);
            return ResponseEntity.ok(savedRoom);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // GET all Rooms
    @GetMapping
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // GET Room by ID
    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable Long id) {
        return roomRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE Room
    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom) {
        return roomRepository.findById(id)
                .map(room -> {
                    room.setRoomNumber(updatedRoom.getRoomNumber());
                    room.setType(updatedRoom.getType());
                    room.setCapacity(updatedRoom.getCapacity());
                    room.setOccupied(updatedRoom.getOccupied());
                    return ResponseEntity.ok(roomRepository.save(room));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE Room
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        if (roomRepository.existsById(id)) {
            roomRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET available rooms (where occupied < capacity)
    @GetMapping("/available")
    public List<Room> getAvailableRooms() {
        List<Room> allRooms = roomRepository.findAll();
        return allRooms.stream()
                .filter(room -> room.getOccupied() < room.getCapacity())
                .toList();
    }
}
