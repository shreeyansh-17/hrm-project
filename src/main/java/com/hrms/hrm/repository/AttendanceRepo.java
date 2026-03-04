package com.hrms.hrm.repository;
import com.hrms.hrm.model.Attendance;
import com.hrms.hrm.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//import java.time.LocalDate;
import java.util.List;


/*
* Keyword   Meaning
* findBy    SELECT
* countBy   COUNT
* existsBy  EXISTS (returns boolean)
* deleteBy  DELETE
* And       AND condition
* Or        OR condition
*/



@Repository
// optional as this interface already extends jpaRepo
// it will be scanned automatically by spring for bean creation

public interface AttendanceRepo extends JpaRepository<Attendance,Long> {

    List<Attendance> findByEmployeeId(Long employeeid);
    // Spring auto-generates:
    // SELECT * FROM attendance WHERE employee_id = ?

    long countByEmployeeId(Long employeeId);
    // Spring auto-generates this SQL:
    // SELECT COUNT(*) FROM attendance WHERE employee_id = ?

//    boolean existsByEmployeeIdAndDate(Long employeeId, LocalDate date);
//    // Spring auto-generates:
//    // SELECT COUNT(*) > 0 FROM attendance WHERE employee_id = ? AND date = ?

    long countByEmployeeIdAndStatus(Long employeeId, Status status);
}
