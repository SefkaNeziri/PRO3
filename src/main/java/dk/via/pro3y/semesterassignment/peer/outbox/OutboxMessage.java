package dk.via.pro3y.semesterassignment.peer.outbox;

import java.time.LocalDateTime;
import java.util.UUID;

public record OutboxMessage(
        long id,
        UUID eventId,
        String destination,
        String eventType,
        String payload,
        LocalDateTime createdAt,
        boolean sent
) {
}