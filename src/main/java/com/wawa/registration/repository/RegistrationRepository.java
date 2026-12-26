package com.wawa.registration.repository;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSourceUtils;
import org.springframework.stereotype.Repository;

import com.wawa.registration.model.Registration;

@Repository
public class RegistrationRepository {
  private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
  private final RowMapper<Registration> rowMapper = new BeanPropertyRowMapper<>(Registration.class);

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

  public List<Registration> findAll() {
    String sql = """
        SELECT *
        FROM registrations
        """;
    return namedParameterJdbcTemplate.query(sql, rowMapper);
  }

  public List<Registration> findByStudentId(Long studentId) {
    String sql = """
        SELECT *
        FROM registrations
        WHERE student_id = :studentId
        """;

    MapSqlParameterSource params = new MapSqlParameterSource("studentId", studentId);

    return namedParameterJdbcTemplate.query(sql, params, rowMapper);
  }

  public List<Registration> findByEventId(Long eventId) {
    String sql = """
        SELECT *
        FROM registrations
        WHERE event_id = :eventId
        """;

    MapSqlParameterSource params = new MapSqlParameterSource("eventId", eventId);

    return namedParameterJdbcTemplate.query(sql, params, rowMapper);
  }
}
