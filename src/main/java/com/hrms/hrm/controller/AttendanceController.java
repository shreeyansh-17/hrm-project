package com.hrms.hrm.controller;

import com.hrms.hrm.model.Attendance;
import com.hrms.hrm.model.Status;
import com.hrms.hrm.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    AttendanceService attendService;

    @PostMapping("/mark/{id}")
    public ResponseEntity<?> addAttendance(@PathVariable Long id,@RequestBody Attendance attendance){
        try {
            Attendance saved = attendService.markAttendance(id, attendance);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        }
        catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/all")
    public List<Attendance> showAll(){
        return attendService.getAttendance();
    }

    // Total attendance count (all employees)
    @GetMapping("/count")
    public ResponseEntity<?> getTotalCount() {
        long count = attendService.getTotalAttendanceCount();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    // Specific employee's total attendance count
    @GetMapping("/count/{id}")
    public ResponseEntity<?> getEmployeeCount(@PathVariable Long id) {
        long count = attendService.getEmployeeAttendanceCount(id);
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    // Specific employee's present/absent count
    @GetMapping("/count/{id}/{status}")                             // not taking  status in lowercase
    public ResponseEntity<?> getEmployeeCountByStatus(
            @PathVariable Long id,
            @PathVariable Status status) {
        long count = attendService.getEmployeeAttendanceByStatus(id, status);
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    // Full attendance list for one employee
    @GetMapping("/employee/{id}")
    public ResponseEntity<?> getByEmployee(@PathVariable Long id) {
        List<Attendance> list = attendService.getAttendanceByEmployee(id);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
