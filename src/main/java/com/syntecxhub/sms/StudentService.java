package com.syntecxhub.sms;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private int nextId = 1;

    public void addStudent(String name, int age, String email) {
        Student student = new Student(nextId++, name, age, email);
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            System.out.println("----------------------------------------------------------------");
            System.out.printf("| %-5s | %-20s | %-3s | %-25s |\n", "ID", "Name", "Age", "Email");
            System.out.println("----------------------------------------------------------------");
            for (Student student : students) {
                System.out.println(student);
            }
            System.out.println("----------------------------------------------------------------");
        }
    }

    public void updateStudent(int id, String name, int age, String email) {
        Optional<Student> studentOpt = findStudentById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setName(name);
            student.setAge(age);
            student.setEmail(email);
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void deleteStudent(int id) {
        Optional<Student> studentOpt = findStudentById(id);
        if (studentOpt.isPresent()) {
            students.remove(studentOpt.get());
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private Optional<Student> findStudentById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }
}
