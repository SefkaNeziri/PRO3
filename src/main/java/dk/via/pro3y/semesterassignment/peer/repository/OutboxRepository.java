package dk.via.pro3y.semesterassignment.peer.repository;

import dk.via.pro3y.semesterassignment.peer.outbox.OutboxMessage;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class OutboxRepository {

    private final JdbcTemplate jdbcTemplate;

    public OutboxRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(String destination, String eventType, String payload) {
        String sql = """
                INSERT INTO outbox (destination, event_type, payload)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(sql, destination, eventType, payload);
    }

    public List<OutboxMessage> findPending() {
        String sql = """
                SELECT * FROM outbox
                WHERE sent = FALSE
                ORDER BY created_at
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new OutboxMessage(
                rs.getLong("id"),
                rs.getObject("event_id", java.util.UUID.class),
                rs.getString("destination"),
                rs.getString("event_type"),
                rs.getString("payload"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getBoolean("sent")
        ));
    }

    public void markSent(long id) {
        String sql = "UPDATE outbox SET sent = TRUE WHERE id = ?";

        jdbcTemplate.update(sql, id);
    }
}