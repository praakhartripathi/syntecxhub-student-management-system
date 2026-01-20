package com.syntecxhub.sms;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    studentService.viewAllStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        int age = getIntInput("Enter Age: ");
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        studentService.addStudent(name, age, email);
    }

    private static void updateStudent() {
        int id = getIntInput("Enter Student ID to update: ");
        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();
        int age = getIntInput("Enter New Age: ");
        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();

        studentService.updateStudent(id, name, age, email);
    }

    private static void deleteStudent() {
        int id = getIntInput("Enter Student ID to delete: ");
        studentService.deleteStudent(id);
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.print(prompt);
            scanner.next(); // consume invalid input
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // consume newline left-over
        return input;
    }
}
