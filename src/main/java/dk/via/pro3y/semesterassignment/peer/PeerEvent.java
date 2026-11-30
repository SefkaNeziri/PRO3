package dk.via.pro3y.semesterassignment.peer;

import java.util.UUID;

public record PeerEvent(
        UUID eventId,
        String eventType,
        String payload
) {
}