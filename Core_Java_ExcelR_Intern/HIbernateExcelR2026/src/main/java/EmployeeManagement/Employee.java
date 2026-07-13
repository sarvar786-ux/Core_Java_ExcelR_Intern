package EmployeeManagement;
public class Employee {

    private int eno;
    private String ename;
    private double salary;
    private String dept;
    private String gender;
    private String dob;

    public Employee(int eno,String ename,double salary,String dept,String gender,String dob)
    {
        this.eno=eno;
        this.ename=ename;
        this.salary=salary;
        this.dept=dept;
        this.gender=gender;
        this.dob=dob;
    }

    public int getEno() {
        return eno;
    }

    public String getEname() {
        return ename;
    }

    public double getSalary() {
        return salary;
    }

    public String getDept() {
        return dept;
    }

    public String getGender() {
        return gender;
    }

    public String getDob() {
        return dob;
    }
}