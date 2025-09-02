package com.hostel.management.service;

import com.hostel.management.model.Staff;
import com.hostel.management.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffServiceImpl implements StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Override
    public Staff addStaff(Staff staff) {
        return staffRepository.save(staff);
    }

    @Override
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    @Override
    public Staff getStaffById(Long id) {
        return staffRepository.findById(id).orElse(null);
    }

    @Override
    public Staff updateStaff(Long id, Staff updatedStaff) {
        Staff staff = staffRepository.findById(id).orElse(null);
        if (staff != null) {
            staff.setName(updatedStaff.getName());
            staff.setEmail(updatedStaff.getEmail());
            staff.setContact(updatedStaff.getContact());
            staff.setRole(updatedStaff.getRole());
            staff.setAddress(updatedStaff.getAddress());
            return staffRepository.save(staff);
        }
        return null;
    }

    @Override
    public void deleteStaff(Long id) {
        staffRepository.deleteById(id);
    }
}
