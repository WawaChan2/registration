package com.wawa.registration.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.wawa.registration.model.Event;

@Repository
public class EventRepository {
  private final JdbcTemplate jdbcTemplate;
  private final RowMapper<Event> rowMapper = new BeanPropertyRowMapper<>(Event.class);

  public EventRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  public int save(Event event) {
    String sql = """
        INSERT INTO events (title, description, venue, start_datetime, end_datetime, max_capacity, registration_deadline)
        VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
    return jdbcTemplate.update(sql, event.getTitle(), event.getDescription(), event.getVenue(),
        event.getStartDatetime(), event.getEndDatetime(), event.getMaxCapacity(), event.getRegistrationDeadline());
  }

  public List<Event> findAll() {
    String sql = """
        SELECT *
        FROM events
        """;
    return jdbcTemplate.query(sql, rowMapper);
  }

  public Optional<Event> findById(Long id) {
    String sql = """
        SELECT *
        FROM events
        WHERE id = ?
        """;
    return jdbcTemplate.queryForStream(sql, rowMapper, id).findFirst();
  }

}
