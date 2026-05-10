package com.example.studentmanagement;

import java.util.ArrayList;

public class StudentGradeManagement {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Alice", 89.5));
        students.add(new Student(2, "Bob", 76.0));
        students.add(new Student(3, "Charlie", 92.3));

        System.out.println("Student Grade Management System");
        System.out.println("===============================");

        for (Student student : students) {
            student.displayStudentInfo();
        }
    }
}
