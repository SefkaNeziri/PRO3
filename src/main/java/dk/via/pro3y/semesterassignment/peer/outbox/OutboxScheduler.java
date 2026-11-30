package dk.via.pro3y.semesterassignment.peer.outbox;

import dk.via.pro3y.semesterassignment.peer.service.OutboxDeliveryService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OutboxScheduler {

    private final OutboxDeliveryService outboxDeliveryService;

    public OutboxScheduler(OutboxDeliveryService outboxDeliveryService) {
        this.outboxDeliveryService = outboxDeliveryService;
    }

    @Scheduled(fixedDelay = 5000)
    public void deliverEvents() {
        outboxDeliveryService.deliverPendingEvents();
    }
}