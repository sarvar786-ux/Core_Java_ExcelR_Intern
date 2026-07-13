package com.employee.EmployeeManagementHibernate;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    private int eno;

    private String ename;

    private double salary;

    private String dept;

    private String gender;

    private LocalDate dob;

    public Employee() {
    }

    public Employee(int eno, String ename, double salary,
                    String dept, String gender, LocalDate dob) {

        this.eno = eno;
        this.ename = ename;
        this.salary = salary;
        this.dept = dept;
        this.gender = gender;
        this.dob = dob;
    }

    // Generate Getters and Setters
}