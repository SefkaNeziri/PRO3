package dk.via.pro3y.semesterassignment.peer.service;

import dk.via.pro3y.semesterassignment.peer.outbox.OutboxMessage;
import dk.via.pro3y.semesterassignment.peer.repository.OutboxRepository;
import dk.via.pro3y.semesterassignment.peer.PeerEvent;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OutboxDeliveryService {

    private final OutboxRepository outboxRepository;
    private final RestClient restClient;

    public OutboxDeliveryService(OutboxRepository outboxRepository) {
        this.outboxRepository = outboxRepository;
        this.restClient = RestClient.create();
    }

    public void deliverPendingEvents() {
        for (OutboxMessage message : outboxRepository.findPending()) {
            try {
                PeerEvent event = new PeerEvent(
                        message.eventId(),
                        message.eventType(),
                        message.payload()
                );

                restClient.post()
                        .uri(message.destination() + "/api/peer/events")
                        .body(event)
                        .retrieve()
                        .toBodilessEntity();

                outboxRepository.markSent(message.id());
            } catch (Exception e) {
                System.out.println("Could not deliver event: " + message.eventId());
            }
        }
    }
}