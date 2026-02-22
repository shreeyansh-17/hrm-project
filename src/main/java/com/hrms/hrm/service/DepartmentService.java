package com.hrms.hrm.service;

import com.hrms.hrm.model.Department;
import com.hrms.hrm.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    DepartmentRepo deptrepo;



    public List<Department> getDepartments() {
        return deptrepo.findAll();
    }



    public Department addDepartment(Department dept) {
        try {
            return deptrepo.save(dept);
        } catch (DataIntegrityViolationException e) {
            /*
            data integrity violation happens when Database throws SQL constraint violation
            Hibernate catches it
            Spring converts it into DataIntegrityViolationException

             */
            throw new RuntimeException("Department with same name and location already exists");
        }
    }

}
