package EmployeeManagement;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {

    Connection con;

    public EmployeeDAO() throws Exception
    {
        con=DBConnection.getConnection();
    }

    // Add Single Employee
    public void addEmployee(Employee e)throws Exception
    {
        String sql="insert into employee values(?,?,?,?,?,?)";

        PreparedStatement ps=con.prepareStatement(sql);

        ps.setInt(1,e.getEno());
        ps.setString(2,e.getEname());
        ps.setDouble(3,e.getSalary());
        ps.setString(4,e.getDept());
        ps.setString(5,e.getGender());
        ps.setString(6,e.getDob());

        ps.executeUpdate();

        System.out.println("Employee Added Successfully.");
    }

    // Batch Insert

    public void batchInsert(List<Employee> list)throws Exception
    {
        String sql="insert into employee values(?,?,?,?,?,?)";

        PreparedStatement ps=con.prepareStatement(sql);

        for(Employee e:list)
        {
            ps.setInt(1,e.getEno());
            ps.setString(2,e.getEname());
            ps.setDouble(3,e.getSalary());
            ps.setString(4,e.getDept());
            ps.setString(5,e.getGender());
            ps.setString(6,e.getDob());

            ps.addBatch();
        }

        ps.executeBatch();

        System.out.println("Batch Insert Successful.");
    }

    // Update

    public void updateEmployee(int id,String name,String dept,double salary)throws Exception
    {
        String sql="update employee set ename=?,dept=?,salary=? where eno=?";

        PreparedStatement ps=con.prepareStatement(sql);

        ps.setString(1,name);
        ps.setString(2,dept);
        ps.setDouble(3,salary);
        ps.setInt(4,id);

        ps.executeUpdate();

        System.out.println("Updated Successfully.");
    }

    // Delete

    public void deleteEmployee(int id)throws Exception
    {
        String sql="delete from employee where eno=?";

        PreparedStatement ps=con.prepareStatement(sql);

        ps.setInt(1,id);

        ps.executeUpdate();

        System.out.println("Deleted Successfully.");
    }

    // Search by ID

    public void displayById(int id)throws Exception
    {
        PreparedStatement ps=con.prepareStatement("select * from employee where eno=?");

        ps.setInt(1,id);

        ResultSet rs=ps.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                    rs.getDouble(3)+" "+rs.getString(4)+" "+
                    rs.getString(5)+" "+rs.getDate(6));
        }
    }

    // Department Wise

    public void displayDept(String dept)throws Exception
    {
        PreparedStatement ps=con.prepareStatement("select * from employee where dept=?");

        ps.setString(1,dept);

        ResultSet rs=ps.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                    rs.getDouble(3)+" "+rs.getString(4)+" "+
                    rs.getString(5)+" "+rs.getDate(6));
        }
    }

    // Gender Wise

    public void displayGender(String gender)throws Exception
    {
        PreparedStatement ps=con.prepareStatement("select * from employee where gender=?");

        ps.setString(1,gender);

        ResultSet rs=ps.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                    rs.getDouble(3)+" "+rs.getString(4)+" "+
                    rs.getString(5)+" "+rs.getDate(6));
        }
    }

    // Born After Year

    public void bornAfter(int year)throws Exception
    {
        PreparedStatement ps=con.prepareStatement(
        "select * from employee where YEAR(dob)>?");

        ps.setInt(1,year);

        ResultSet rs=ps.executeQuery();

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2));
        }
    }

    // Max Salary

    public void maxSalary()throws Exception
    {
        ResultSet rs=con.createStatement().executeQuery(
        "select * from employee where salary=(select max(salary) from employee)");

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
        }
    }

    // Maximum Age

    public void maxAge()throws Exception
    {
        ResultSet rs=con.createStatement().executeQuery(
        "select * from employee order by dob limit 1");

        while(rs.next())
        {
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDate(6));
        }
    }

}