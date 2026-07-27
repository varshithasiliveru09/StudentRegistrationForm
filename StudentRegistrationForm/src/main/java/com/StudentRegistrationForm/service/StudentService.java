package com.StudentRegistrationForm.service;

import java.util.List;

import com.StudentRegistrationForm.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);

    Student updateStudent(Student student);

    void deleteStudent(int id);

}