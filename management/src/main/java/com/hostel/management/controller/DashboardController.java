package com.hostel.management.controller;

import com.hostel.management.model.Staff;
import com.hostel.management.service.RoomService;
import com.hostel.management.service.StudentService;
import com.hostel.management.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private RoomService roomService;

    @Autowired
    private StaffService staffService;

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // Student and Room stats
        stats.put("totalStudents", studentService.getTotalStudents());
        stats.put("totalRooms", roomService.getTotalRooms());
        stats.put("occupiedRooms", roomService.getOccupiedRooms());
        stats.put("availableRooms", roomService.getAvailableRooms());

        // Staff Summary by Role
        List<Staff> staffList = staffService.getAllStaff();
        Map<String, Long> staffSummary = staffList.stream()
                .collect(Collectors.groupingBy(Staff::getRole, Collectors.counting()));
        stats.put("staffSummary", staffSummary);

        return stats;
    }
}
