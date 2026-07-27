package com.StudentRegistrationForm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.StudentRegistrationForm.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}