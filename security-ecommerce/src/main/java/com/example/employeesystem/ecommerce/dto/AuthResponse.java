package com.example.employeesystem.dao;

import com.example.employeesystem.config.DatabaseConnection;
import com.example.employeesystem.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // CREATE

    public void addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employee " +
                "(first_name,last_name,email,salary,department_id) " +
                "VALUES (?,?,?,?,?)";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setString(3, employee.getEmail());
            ps.setDouble(4, employee.getSalary());
            ps.setInt(5, employee.getDepartmentId());

            ps.executeUpdate();

            System.out.println("Employee Added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ

    public List<Employee> getAllEmployees() {

        List<Employee> employees = new ArrayList<>();

        String sql = "SELECT * FROM employee";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             Statement stmt =
                     conn.createStatement();

             ResultSet rs =
                     stmt.executeQuery(sql)) {

            while (rs.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(
                        rs.getInt("employee_id"));

                employee.setFirstName(
                        rs.getString("first_name"));

                employee.setLastName(
                        rs.getString("last_name"));

                employee.setEmail(
                        rs.getString("email"));

                employee.setSalary(
                        rs.getDouble("salary"));

                employee.setDepartmentId(
                        rs.getInt("department_id"));

                employees.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }

    // UPDATE

    public void updateSalary(
            int employeeId,
            double salary) {

        String sql =
                "UPDATE employee " +
                "SET salary=? " +
                "WHERE employee_id=?";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, employeeId);

            ps.executeUpdate();

            System.out.println("Employee Updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE

    public void deleteEmployee(int employeeId) {

        String sql =
                "DELETE FROM employee " +
                "WHERE employee_id=?";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            ps.executeUpdate();

            System.out.println("Employee Deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH

    public List<Employee> searchEmployee(
            String keyword) {

        List<Employee> employees =
                new ArrayList<>();

        String sql =
                "SELECT * FROM employee " +
                "WHERE first_name ILIKE ? " +
                "OR last_name ILIKE ?";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee employee =
                        new Employee();

                employee.setEmployeeId(
                        rs.getInt("employee_id"));

                employee.setFirstName(
                        rs.getString("first_name"));

                employee.setLastName(
                        rs.getString("last_name"));

                employee.setEmail(
                        rs.getString("email"));

                employee.setSalary(
                        rs.getDouble("salary"));

                employee.setDepartmentId(
                        rs.getInt("department_id"));

                employees.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }

    // FILTER BY DEPARTMENT

    public List<Employee> getEmployeesByDepartment(
            int departmentId) {

        List<Employee> employees =
                new ArrayList<>();

        String sql =
                "SELECT * FROM employee " +
                "WHERE department_id=?";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setInt(1, departmentId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Employee employee =
                        new Employee();

                employee.setEmployeeId(
                        rs.getInt("employee_id"));

                employee.setFirstName(
                        rs.getString("first_name"));

                employee.setLastName(
                        rs.getString("last_name"));

                employee.setEmail(
                        rs.getString("email"));

                employee.setSalary(
                        rs.getDouble("salary"));

                employee.setDepartmentId(
                        rs.getInt("department_id"));

                employees.add(employee);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employees;
    }
}