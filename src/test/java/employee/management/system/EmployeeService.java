// EmployeeService.java
package employee.management.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeService {
    private Connection conn;

    public EmployeeService(Connection conn) {
        this.conn = conn;
    }

    public void addEmployee(Employee emp) throws Exception {
        String query = "insert into employee values(?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, emp.getName());
        ps.setString(2, emp.getFname());
        ps.setString(3, emp.getDob());
        ps.setString(4, emp.getSalary());
        ps.setString(5, emp.getAddress());
        ps.setString(6, emp.getPhone());
        ps.setString(7, emp.getEmail());
        ps.setString(8, emp.getEducation());
        ps.setString(9, emp.getDesignation());
        ps.setString(10, emp.getEmpId());
        ps.executeUpdate();
    }

    public void updateEmployee(Employee emp) throws Exception {
        String query = "update employee set fname=?, salary=?, address=?, phone=?, email=?, education=?, designation=? where empId=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, emp.getFname());
        ps.setString(2, emp.getSalary());
        ps.setString(3, emp.getAddress());
        ps.setString(4, emp.getPhone());
        ps.setString(5, emp.getEmail());
        ps.setString(6, emp.getEducation());
        ps.setString(7, emp.getDesignation());
        ps.setString(8, emp.getEmpId());
        ps.executeUpdate();
    }

    public boolean validateLogin(String username, String password) throws Exception {
        String query = "select * from login where username=? and password=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public void deleteEmployee(String empId) throws Exception {
        String query = "delete from employee where empId=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, empId);
        ps.executeUpdate();
    }

    public Employee getEmployeeById(String empId) throws Exception {
        String query = "select * from employee where empId=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, empId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Employee(rs.getString("name"), rs.getString("fname"), rs.getString("dob"),
                    rs.getString("salary"), rs.getString("address"), rs.getString("phone"),
                    rs.getString("email"), rs.getString("education"), rs.getString("designation"),
                    rs.getString("empId"));
        }
        return null;
    }
}
