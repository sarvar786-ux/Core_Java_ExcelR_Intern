package EmployeeManagement;
import java.util.*;

public class Employee2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            EmployeeDAO dao = new EmployeeDAO();

            while (true) {

                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM USING JDBC =====");
                System.out.println("1. Add Single Employee");
                System.out.println("2. Add Multiple Employees (Batch)");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Display Employee By ID");
                System.out.println("6. Display Department Wise");
                System.out.println("7. Display Gender Wise");
                System.out.println("8. Display Employees Born After Year");
                System.out.println("9. Employee With Maximum Salary");
                System.out.println("10. Employee With Maximum Age");
                System.out.println("11. Exit");

                System.out.print("Enter Choice : ");
                int choice = sc.nextInt();

                switch (choice) {

                case 1:

                    System.out.print("Employee ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name : ");
                    String name = sc.nextLine();

                    System.out.print("Salary : ");
                    double salary = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Department : ");
                    String dept = sc.nextLine();

                    System.out.print("Gender : ");
                    String gender = sc.nextLine();

                    System.out.print("DOB (yyyy-mm-dd): ");
                    String dob = sc.nextLine();

                    Employee e = new Employee(id, name, salary, dept, gender, dob);

                    dao.addEmployee(e);

                    break;

                case 2:

                    System.out.print("How many employees? ");
                    int n = sc.nextInt();

                    sc.nextLine();

                    List<Employee> list = new ArrayList<>();

                    for (int i = 1; i <= n; i++) {

                        System.out.println("\nEmployee " + i);

                        System.out.print("ID : ");
                        id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Name : ");
                        name = sc.nextLine();

                        System.out.print("Salary : ");
                        salary = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Department : ");
                        dept = sc.nextLine();

                        System.out.print("Gender : ");
                        gender = sc.nextLine();

                        System.out.print("DOB (yyyy-mm-dd): ");
                        dob = sc.nextLine();

                        list.add(new Employee(id, name, salary, dept, gender, dob));
                    }

                    dao.batchInsert(list);

                    break;

                case 3:

                    System.out.print("Employee ID : ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Name : ");
                    name = sc.nextLine();

                    System.out.print("New Department : ");
                    dept = sc.nextLine();

                    System.out.print("New Salary : ");
                    salary = sc.nextDouble();

                    dao.updateEmployee(id, name, dept, salary);

                    break;

                case 4:

                    System.out.print("Employee ID : ");
                    id = sc.nextInt();

                    dao.deleteEmployee(id);

                    break;

                case 5:

                    System.out.print("Employee ID : ");
                    id = sc.nextInt();

                    dao.displayById(id);

                    break;

                case 6:

                    sc.nextLine();

                    System.out.print("Department : ");
                    dept = sc.nextLine();

                    dao.displayDept(dept);

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Gender : ");
                    gender = sc.nextLine();

                    dao.displayGender(gender);

                    break;

                case 8:

                    System.out.print("Year : ");
                    int year = sc.nextInt();

                    dao.bornAfter(year);

                    break;

                case 9:

                    dao.maxSalary();

                    break;

                case 10:

                    dao.maxAge();

                    break;

                case 11:

                    System.out.println("Thank You");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");

                }

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}