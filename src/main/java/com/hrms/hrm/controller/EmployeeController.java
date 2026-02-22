package com.hrms.hrm.controller;


import com.hrms.hrm.model.Employee;
import com.hrms.hrm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService empservice;

    @GetMapping("/")
    public String greet(){
        return "Hello, this is HRMS ";
    }


    @GetMapping("/all")
    public List<Employee> employeeList(){
        return empservice.findAll();
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> searchEmployeeById(@PathVariable long id) {
        Employee emp = empservice.getById(id);
        return  new ResponseEntity<>(emp, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Employee emp) {
        try {

            Employee emp1 = empservice.addEmployee(emp);
            return new ResponseEntity<>(emp1, HttpStatus.CREATED);
        }
        catch(Exception e){

            // Something went wrong because of client input, so send back 400 status and the error message.
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable long id, @RequestBody Employee emp) {

        try {
            Employee emp1 = empservice.updateEmployee(id, emp);
            return new ResponseEntity<>(emp1, HttpStatus.OK);
        }
        catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> removeEmployee(@PathVariable long id) {

        Employee emp = empservice.getById(id);

        if(emp != null){
            empservice.removeEmployee(id);
            return new ResponseEntity<>("Employee Deleted",HttpStatus.OK);
        }
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

//    @GetMapping("/employee/search/{keyword}")
//    public ResponseEntity<List<Employee>> searchEmployeeBy(@PathVariable String keyword){
//        return new ResponseEntity<>(empservice.findByname(keyword),HttpStatus.ACCEPTED);
//    }
}

