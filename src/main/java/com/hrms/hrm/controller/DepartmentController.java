package com.hrms.hrm.controller;


import com.hrms.hrm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hrms.hrm.model.Department;

import java.util.List;

@RestController("/department")
public class DepartmentController {
    @Autowired
    DepartmentService deptservice;

    @GetMapping("/all")
    public List<Department> findAll() {
        return deptservice.getDepartments();
    }




    @PostMapping("/add")
    public ResponseEntity<?> addDepartment(@RequestBody Department department) {
        try {
            Department dept = deptservice.addDepartment(department);
            return new ResponseEntity<>(dept, HttpStatus.CREATED);
        }
        catch(DataIntegrityViolationException e){
            return new ResponseEntity<>("Duplicate department",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
//