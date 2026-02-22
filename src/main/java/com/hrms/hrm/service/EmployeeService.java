package com.hrms.hrm.service;

import com.hrms.hrm.model.Employee;
import com.hrms.hrm.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo emprepo;

    public List<Employee> findAll() {
        return emprepo.findAll();
    }

    public Employee addEmployee(Employee emp) throws IOException {
        return emprepo.save(emp);
    }

    public Employee getById(long id) {
        return emprepo.findById(id).orElse(new Employee());
        //(null) might throw null pointer exception if not handled)
    }

    public void removeEmployee(long id) {
        emprepo.deleteById(id);
    }

    public Employee updateEmployee(long id, Employee emp) {
        Employee emp2 = emprepo.findById(id).orElse(new Employee());
        emp2.setName(emp.getName());
        emp2.setSalary(emp.getSalary());
        emp2.setAge(emp.getAge());
        emp2.setDepartment(emp.getDepartment());
        emp2.setGender(emp.getGender());
        return emprepo.save(emp);
    }

//
//    public List<Employee> findByname(String keyword) {
//        return emprepo.findByName(keyword);
//    }
}
