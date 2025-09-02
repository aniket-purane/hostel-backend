package com.hostel.management.service;

import com.hostel.management.model.Room;
import com.hostel.management.model.Student;
import com.hostel.management.repository.RoomRepository;
import com.hostel.management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoomRepository roomRepository;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by id
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Add new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Update student
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setCourse(studentDetails.getCourse());
        student.setAge(studentDetails.getAge());

        if (studentDetails.getRoom() != null && studentDetails.getRoom().getId() != null) {
            Room room = roomRepository.findById(studentDetails.getRoom().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Room not found with id: " + studentDetails.getRoom().getId()));
            student.setRoom(room);
        }

        return studentRepository.save(student);
    }

    // Delete student
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    // Assign room
    public Student assignRoom(Long studentId, Long roomId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with id: " + roomId));

        if (room.getOccupied() >= room.getCapacity()) {
            throw new IllegalStateException("Room is already full");
        }

        if (student.getRoom() != null) {
            Room oldRoom = student.getRoom();
            oldRoom.setOccupied(oldRoom.getOccupied() - 1);
            roomRepository.save(oldRoom);
        }

        student.setRoom(room);
        room.setOccupied(room.getOccupied() + 1);
        roomRepository.save(room);

        return studentRepository.save(student);
    }

    // Unassign room
    public Student unassignRoom(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));

        if (student.getRoom() != null) {
            Room oldRoom = student.getRoom();
            oldRoom.setOccupied(oldRoom.getOccupied() - 1);
            roomRepository.save(oldRoom);
            student.setRoom(null);
        }

        return studentRepository.save(student);
    }

    // For Dashboard
    public long getTotalStudents() {
        return studentRepository.count();
    }


    public Long getStudentCount() {
        return studentRepository.count();
    }
}
