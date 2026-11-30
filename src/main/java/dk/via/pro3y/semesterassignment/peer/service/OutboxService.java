package dk.via.pro3y.semesterassignment.peer.service;

import dk.via.pro3y.semesterassignment.peer.repository.OutboxRepository;
import org.springframework.stereotype.Service;

@Service
public class OutboxService {

    private final OutboxRepository outboxRepository;

    public OutboxService(OutboxRepository outboxRepository) {
        this.outboxRepository = outboxRepository;
    }

    public void addEvent(String destination, String eventType, String payload) {
        outboxRepository.save(destination, eventType, payload);
    }
}