package com.example.service;

import com.example.dao.StudentDAO;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {

    @Autowired
    private StudentDAO studentDAO;

    @Transactional
    public void makePayment(int studentId, double amount) {
        Student student = studentDAO.getStudent(studentId);
        student.setBalance(student.getBalance() - amount);
        studentDAO.saveStudent(student);
    }

    @Transactional
    public void processRefund(int studentId, double amount) {
        Student student = studentDAO.getStudent(studentId);
        student.setBalance(student.getBalance() + amount);
        studentDAO.saveStudent(student);
    }
}
