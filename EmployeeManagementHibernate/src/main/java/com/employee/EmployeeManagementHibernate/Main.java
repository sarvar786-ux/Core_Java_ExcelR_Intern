package com.employee.EmployeeManagementHibernate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Single Employee");
            System.out.println("2. Add Multiple Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display Employee By ID");
            System.out.println("6. Display Department Wise");
            System.out.println("7. Display Gender Wise");
            System.out.println("8. Display Employees Born After Year");
            System.out.println("9. Employee With Maximum Salary");
            System.out.println("10. Employee With Maximum Age");
            System.out.println("11. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                System.out.print("Employee No : ");
                int eno = sc.nextInt();
                sc.nextLine();

                System.out.print("Employee Name : ");
                String name = sc.nextLine();

                System.out.print("Salary : ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Department : ");
                String dept = sc.nextLine();

                System.out.print("Gender : ");
                String gender = sc.nextLine();

                System.out.print("DOB (yyyy-mm-dd) : ");
                LocalDate dob = LocalDate.parse(sc.nextLine());

                dao.addEmployee(new Employee(eno, name, salary, dept, gender, dob));

                break;

            case 2:

                System.out.print("How Many Employees : ");
                int n = sc.nextInt();
                sc.nextLine();

                List<Employee> list = new ArrayList<>();

                for (int i = 1; i <= n; i++) {

                    System.out.println("\nEmployee " + i);

                    System.out.print("Employee No : ");
                    eno = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Employee Name : ");
                    name = sc.nextLine();

                    System.out.print("Salary : ");
                    salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Department : ");
                    dept = sc.nextLine();

                    System.out.print("Gender : ");
                    gender = sc.nextLine();

                    System.out.print("DOB (yyyy-mm-dd) : ");
                    dob = LocalDate.parse(sc.nextLine());

                    list.add(new Employee(eno, name, salary, dept, gender, dob));

                }

                dao.addMultipleEmployees(list);

                break;

            case 3:

                System.out.print("Employee No : ");
                eno = sc.nextInt();
                sc.nextLine();

                System.out.print("New Name : ");
                name = sc.nextLine();

                System.out.print("New Salary : ");
                salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("New Department : ");
                dept = sc.nextLine();

                System.out.print("New Gender : ");
                gender = sc.nextLine();

                dao.updateEmployee(eno, name, salary, dept, gender);

                break;

            case 4:

                System.out.print("Employee No : ");
                eno = sc.nextInt();

                dao.deleteEmployee(eno);

                break;

            case 5:

                System.out.print("Employee No : ");
                eno = sc.nextInt();

                dao.displayEmployeeById(eno);

                break;

            case 6:

                System.out.print("Department : ");
                dept = sc.nextLine();

                dao.displayDepartmentWise(dept);

                break;

            case 7:

                System.out.print("Gender : ");
                gender = sc.nextLine();

                dao.displayGenderWise(gender);

                break;

            case 8:

                System.out.print("Enter Year : ");
                int year = sc.nextInt();

                dao.displayBornAfterYear(year);

                break;

            case 9:

                dao.employeeWithMaximumSalary();

                break;

            case 10:

                dao.employeeWithMaximumAge();

                break;

            case 11:

                System.out.println("Thank You...");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice");

            }

        }

    }

}