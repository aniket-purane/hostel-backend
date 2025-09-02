package com.hostel.management.service;

import com.hostel.management.model.Room;
import com.hostel.management.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    public Room updateRoom(Long id, Room updatedRoom) {
        Room room = roomRepository.findById(id).orElse(null);
        if (room != null) {
            if (updatedRoom.getRoomNumber() != null) {
                room.setRoomNumber(updatedRoom.getRoomNumber());
            }
            if (updatedRoom.getType() != null) {
                room.setType(updatedRoom.getType());
            }
            if (updatedRoom.getCapacity() != null) {
                room.setCapacity(updatedRoom.getCapacity());
            }
            if (updatedRoom.getOccupied() != null) {
                room.setOccupied(updatedRoom.getOccupied());
            }
            return roomRepository.save(room);
        }
        return null;
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    public long getTotalRooms() {
        return roomRepository.count();
    }

    public long getOccupiedRooms() {
        return roomRepository.findAll().stream()
                .filter(room -> room.getOccupied() != null && room.getOccupied() > 0)
                .count();
    }

    public long getAvailableRooms() {
        return roomRepository.findAll().stream()
                .filter(room -> room.getOccupied() != null &&
                        room.getCapacity() != null &&
                        room.getOccupied() < room.getCapacity())
                .count();
    }
}
