package com.wawa.registration.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wawa.registration.model.Student;
import com.wawa.registration.repository.StudentRepository;

@Service
public class StudentService {
  private final StudentRepository studentRepository;

  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  @Transactional
  public int registerStudent(Student student) {
    if (studentRepository.existsByMatricNumber(student.getMatricNumber()))
      throw new IllegalArgumentException("Matric number already in use");

    if (studentRepository.existsByEmail(student.getEmail()))
      throw new IllegalArgumentException("Email already in use");

    return studentRepository.save(student);
  }

  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  public Optional<Student> getStudentById(Long id) {
    return studentRepository.findById(id);
  }
}
