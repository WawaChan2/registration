package com.wawa.registration.repository;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSourceUtils;
import org.springframework.stereotype.Repository;

import com.wawa.registration.model.DisplayRegistration;
import com.wawa.registration.model.Registration;

@Repository
public class RegistrationRepository {
  private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
  private final RowMapper<DisplayRegistration> rowMapper = new BeanPropertyRowMapper<>(DisplayRegistration.class);

  public RegistrationRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
    this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
  }

  public int[] save(List<Registration> registrations) {
    String sql = """
        INSERT INTO registrations (student_id, event_id, status)
        VALUES (:studentId, :eventId, :status)
        """;
    SqlParameterSource[] batch = SqlParameterSourceUtils.createBatch(registrations);
    return namedParameterJdbcTemplate.batchUpdate(sql, batch);
  }

  public List<DisplayRegistration> findAll() {
    String sql = """
        SELECT
          students.name AS student_name,
          events.title AS event_title,
          registrations.status AS status
        FROM registrations
        JOIN students ON registrations.student_id = students.id
        JOIN events ON registrations.event_id = events.id
        """;
    return namedParameterJdbcTemplate.query(sql, rowMapper);
  }

  public List<DisplayRegistration> findByStudentId(Long studentId) {
    String sql = """
        SELECT
          students.name AS student_name,
          events.title AS event_title,
          registrations.status AS status
        FROM registrations
        JOIN students ON registrations.student_id = students.id
        JOIN events ON registrations.event_id = events.id
        WHERE students.id = :studentId
        """;

    MapSqlParameterSource params = new MapSqlParameterSource("studentId", studentId);

    return namedParameterJdbcTemplate.query(sql, params, rowMapper);
  }

  public List<DisplayRegistration> findByEventId(Long eventId) {
    String sql = """
        SELECT
          students.name AS student_name,
          events.title AS event_title,
          registrations.status AS status
        FROM registrations
        JOIN students ON registrations.student_id = students.id
        JOIN events ON registrations.event_id = events.id
        WHERE events.id = :eventId
        """;

    MapSqlParameterSource params = new MapSqlParameterSource("eventId", eventId);

    return namedParameterJdbcTemplate.query(sql, params, rowMapper);
  }
}
