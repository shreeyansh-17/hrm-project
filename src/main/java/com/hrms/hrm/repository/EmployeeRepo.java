package com.hrms.hrm.repository;

import com.hrms.hrm.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

//    List<Employee> findByName(String name);
//
//    // search by department
//    List<Employee> findByDepartment(String department);
//
//    // search by name containing keyword
//    List<Employee> findByNameContaining(String keyword);
//
//    // search by salary greater than
//    List<Employee> findBySalaryGreaterThan(int salary);
}
