package com.example;

import com.example.config.AppConfig;
import com.example.dao.StudentDAO;
import com.example.model.Course;
import com.example.model.Student;
import com.example.service.FeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentDAO studentDAO = context.getBean(StudentDAO.class);
        FeeService feeService = context.getBean(FeeService.class);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Online Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Fee (Payment)");
            System.out.println("4. Refund Fee");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Student student = new Student();
                    System.out.print("Enter student name: ");
                    student.setName(scanner.nextLine());

                    Course course = new Course();
                    course.setCourseName("Java Programming");
                    course.setDuration("3 Months");
                    student.setCourse(course);

                    student.setBalance(1000);
                    studentDAO.saveStudent(student);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    studentDAO.getAllStudents().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter student ID for payment: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter amount: ");
                    double amount = scanner.nextDouble();
                    feeService.makePayment(id, amount);
                    System.out.println("Payment successful.");
                    break;

                case 4:
                    System.out.print("Enter student ID for refund: ");
                    id = scanner.nextInt();
                    System.out.print("Enter amount: ");
                    amount = scanner.nextDouble();
                    feeService.processRefund(id, amount);
                    System.out.println("Refund successful.");
                    break;

                case 5:
                    System.out.print("Enter student ID to delete: ");
                    id = scanner.nextInt();
                    studentDAO.deleteStudent(id);
                    System.out.println("Student deleted.");
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
        context.close();
    }
}
