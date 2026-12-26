package com.wawa.registration.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.wawa.registration.model.Student;

@Repository
public class StudentRepository {
  private final JdbcTemplate jdbcTemplate;
  private final RowMapper<Student> rowMapper = new BeanPropertyRowMapper<>(Student.class);

  public StudentRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public int save(Student student) {
    String sql = """
        INSERT INTO students (matric_number, name, email)
        VALUES (?, ?, ?)
        """;
    return jdbcTemplate.update(sql, student.getMatricNumber(), student.getName(), student.getEmail());
  }

  public List<Student> findAll() {
    String sql = """
        SELECT *
        FROM students
        """;
    return jdbcTemplate.query(sql, rowMapper);
  }

  public Optional<Student> findById(Long id) {
    String sql = """
        SELECT *
        FROM students
        WHERE id = ?
        """;
    return jdbcTemplate.queryForStream(sql, rowMapper, id).findFirst();
  }

}
