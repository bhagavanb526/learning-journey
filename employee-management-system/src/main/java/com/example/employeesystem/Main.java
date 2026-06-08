package com.example.employeesystem;

import com.example.employeesystem.dao.EmployeeDAO;
import com.example.employeesystem.model.Employee;

public class Main {

    public static void main(String[] args) {

        EmployeeDAO employeeDAO =
                new EmployeeDAO();

        // CREATE

        Employee employee =
                new Employee(
                        "John",
                        "Smith",
                        "john@email.com",
                        75000,
                        1
                );

        employeeDAO.addEmployee(employee);

        // READ

        employeeDAO.getAllEmployees()
                .forEach(e ->
                        System.out.println(
                                e.getEmployeeId() +
                                " " +
                                e.getFirstName() +
                                " " +
                                e.getLastName()
                        ));

        // UPDATE

        employeeDAO.updateSalary(1, 85000);

        // SEARCH

        employeeDAO.searchEmployee("John")
                .forEach(e ->
                        System.out.println(
                                e.getFirstName()));

        // FILTER

        employeeDAO.getEmployeesByDepartment(1)
                .forEach(e ->
                        System.out.println(
                                e.getFirstName()));

        // DELETE

        employeeDAO.deleteEmployee(1);
    }
}