package com.hrms.hrm.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // auto generates id so i don't need to add it manually , java -> db -> id generated using auto increment
    // other options: AUTO (decides seq vs identity) ,  SEQUENCE java -> id gen -> db
    private long id;

    private String  name;
    private int  age;
    private String gender;

    @ManyToOne                         // (default rule = fieldName + "_" + primaryKeyName of department (id))
    @JoinColumn(name="department_id") //
    private Department department ;
    private int salary ;
}
