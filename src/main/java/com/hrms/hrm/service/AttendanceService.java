package com.hrms.hrm.service;

import com.hrms.hrm.model.Attendance;
import com.hrms.hrm.model.Employee;
import com.hrms.hrm.model.Status;
import com.hrms.hrm.repository.AttendanceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepo attendRepo;
    @Autowired
    EmployeeService eService;


    public Attendance markAttendance(Long id ,Attendance attendance){

        Employee emp = eService.getById(id);
        attendance.setEmployee(emp);
        return attendRepo.save(attendance);
    }

    public List<Attendance> getAttendance(){
        return attendRepo.findAll();
    }

    public long getTotalAttendanceCount(){
        return attendRepo.count();                      //built-in JPA method
    }
    public long getEmployeeAttendanceCount(Long id){
        return attendRepo.countByEmployeeId(id);
    }

    public long getEmployeeAttendanceByStatus(Long employeeId, Status status) {
        return attendRepo.countByEmployeeIdAndStatus(employeeId, status);
    }
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        return attendRepo. findByEmployeeId(employeeId);
    }
}
