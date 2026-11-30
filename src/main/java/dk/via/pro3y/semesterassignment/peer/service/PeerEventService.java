package dk.via.pro3y.semesterassignment.peer.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import dk.via.pro3y.semesterassignment.model.AnimalRegistration;
import dk.via.pro3y.semesterassignment.peer.PeerEvent;
import dk.via.pro3y.semesterassignment.peer.repository.InboxRepository;
import dk.via.pro3y.semesterassignment.service.AnimalRegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PeerEventService {

    private final InboxRepository inboxRepository;
    private final AnimalRegistrationService animalRegistrationService;
    private final ObjectMapper objectMapper;

    public PeerEventService(
            InboxRepository inboxRepository,
            AnimalRegistrationService animalRegistrationService,
            ObjectMapper objectMapper) {
        this.inboxRepository = inboxRepository;
        this.animalRegistrationService = animalRegistrationService;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void receiveEvent(PeerEvent event) {
        if (inboxRepository.hasReceived(event.eventId())) {
            return;
        }

        if (event.eventType().equals("ANIMAL_REGISTERED")) {
            try {
                AnimalRegistration animal = objectMapper.readValue(
                        event.payload(),
                        AnimalRegistration.class
                );

                animalRegistrationService.register(animal);

            } catch (Exception e) {
                throw new RuntimeException("Could not process animal event", e);
            }
        }

        inboxRepository.markReceived(event.eventId());
    }
}