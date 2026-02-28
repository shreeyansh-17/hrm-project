package com.hrms.hrm.controller;


import com.hrms.hrm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hrms.hrm.model.Department;

import java.util.List;

@RestController
@RequestMapping("/department")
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

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable long id,@RequestBody Department department) {
        try{
            Department dept = deptservice.updateDepartment(id,department);
            return new ResponseEntity<>(dept,HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable long id) {
        Department existing = deptservice.getByID(id);

        if(existing != null){
            deptservice.removeDepartment(id);
            return new ResponseEntity<>("deleted successfully",HttpStatus.OK);
        }
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}