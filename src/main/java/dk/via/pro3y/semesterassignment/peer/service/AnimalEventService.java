package dk.via.pro3y.semesterassignment.peer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dk.via.pro3y.semesterassignment.model.AnimalRegistration;
import org.springframework.stereotype.Service;

@Service
public class AnimalEventService {

    private final OutboxService outboxService;
    private final ObjectMapper objectMapper;

    public AnimalEventService(OutboxService outboxService, ObjectMapper objectMapper) {
        this.outboxService = outboxService;
        this.objectMapper = objectMapper;
    }

    public void publishAnimalRegistered(String destination, AnimalRegistration animal) {
        try {
            String payload = objectMapper.writeValueAsString(animal);

            outboxService.addEvent(
                    destination,
                    "ANIMAL_REGISTERED",
                    payload
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Could not serialize animal registration", e);
        }
    }
}