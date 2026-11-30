package dk.via.pro3y.semesterassignment.peer.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public class InboxRepository {

    private final JdbcTemplate jdbcTemplate;

    public InboxRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean hasReceived(UUID eventId) {
        String sql = "SELECT EXISTS (SELECT 1 FROM inbox WHERE event_id = ?)";

        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(
                sql,
                Boolean.class,
                eventId
        ));
    }

    public void markReceived(UUID eventId) {
        String sql = "INSERT INTO inbox (event_id) VALUES (?)";

        jdbcTemplate.update(sql, eventId);
    }
}