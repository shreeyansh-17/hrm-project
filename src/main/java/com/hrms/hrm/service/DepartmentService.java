package com.hrms.hrm.service;

import com.hrms.hrm.model.Department;
import com.hrms.hrm.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    // what to do if department not found ------------------------------------------------------------

    public Department updateDepartment(long id, Department department) {
        Department d = deptrepo.findById(id).orElseThrow(() ->
                new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Department not found with id " + id));
        d.setName(department.getName());
        d.setLocation(department.getLocation());
        d.setManager(department.getManager());
        return deptrepo.save(d);
    }

    public void deleteDepartment(long id) {
        deptrepo.deleteById(id);
    }


    public Department getByID(long id) {
        return deptrepo.findById(id).orElse(new Department());
    /*            orElseThrow(() ->
                    new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Department not found with id " + id))
    */
    }

    // does not check if element is present or not
    public void removeDepartment(Long id) {
        deptrepo.deleteById(id);
    }
}

