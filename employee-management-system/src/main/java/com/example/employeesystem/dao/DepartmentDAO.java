package com.example.employeesystem.dao;

import com.example.employeesystem.config.DatabaseConnection;

import java.sql.*;

public class DepartmentDAO {

    public void addDepartment(
            String departmentName) {

        String sql =
                "INSERT INTO department(department_name) VALUES(?)";

        try (Connection conn =
                     DatabaseConnection.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, departmentName);

            ps.executeUpdate();

            System.out.println("Department Added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}