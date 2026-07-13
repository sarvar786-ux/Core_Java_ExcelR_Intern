package com.employee.EmployeeManagementHibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EmployeeDAO {

    // Add Single Employee
    public void addEmployee(Employee emp) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(emp);

        tx.commit();
        session.close();

        System.out.println("Employee Added Successfully.");
    }

    // Add Multiple Employees (Batch)
    public void addMultipleEmployees(List<Employee> list) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {

            for (Employee emp : list) {
                session.persist(emp);
            }

            tx.commit();
            System.out.println("All Employees Added Successfully.");

        } catch (Exception e) {

            tx.rollback();
            e.printStackTrace();

        } finally {

            session.close();

        }
    }

    // Update Employee
    public void updateEmployee(int eno, String name, double salary,
                               String dept, String gender) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, eno);

        if (emp != null) {

            emp.setEname(name);
            emp.setSalary(salary);
            emp.setDept(dept);
            emp.setGender(gender);

            session.merge(emp);

            tx.commit();

            System.out.println("Employee Updated Successfully.");

        } else {

            System.out.println("Employee Not Found.");
            tx.rollback();

        }

        session.close();
    }

    // Delete Employee
    public void deleteEmployee(int eno) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, eno);

        if (emp != null) {

            session.remove(emp);

            tx.commit();

            System.out.println("Employee Deleted Successfully.");

        } else {

            System.out.println("Employee Not Found.");

            tx.rollback();

        }

        session.close();
    }

    // Display Employee By ID
    public void displayEmployeeById(int eno) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Employee emp = session.get(Employee.class, eno);

        if (emp != null) {

            System.out.println("--------------------------------");
            System.out.println("Employee No : " + emp.getEno());
            System.out.println("Employee Name : " + emp.getEname());
            System.out.println("Salary : " + emp.getSalary());
            System.out.println("Department : " + emp.getDept());
            System.out.println("Gender : " + emp.getGender());
            System.out.println("DOB : " + emp.getDob());

        } else {

            System.out.println("Employee Not Found.");

        }

        session.close();
    }

    // Display Department Wise
    public void displayDepartmentWise(String dept) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Employee> query = session.createQuery(
                "from Employee where dept = :d", Employee.class);

        query.setParameter("d", dept);

        List<Employee> list = query.list();

        if (list.isEmpty()) {

            System.out.println("No Employees Found.");

        } else {

            for (Employee emp : list) {

                System.out.println("--------------------------------");
                System.out.println("Employee No : " + emp.getEno());
                System.out.println("Employee Name : " + emp.getEname());
                System.out.println("Salary : " + emp.getSalary());
                System.out.println("Department : " + emp.getDept());
                System.out.println("Gender : " + emp.getGender());
                System.out.println("DOB : " + emp.getDob());

            }

        }

        session.close();
    }
}