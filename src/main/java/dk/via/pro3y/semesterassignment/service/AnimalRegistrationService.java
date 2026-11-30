package dk.via.pro3y.semesterassignment.service;

import dk.via.pro3y.semesterassignment.model.AnimalRegistration;
import dk.via.pro3y.semesterassignment.peer.service.AnimalEventService;
import dk.via.pro3y.semesterassignment.peer.PeerProperties;
import dk.via.pro3y.semesterassignment.repository.AnimalRegistrationRepository;
import dk.via.pro3y.semesterassignment.rest.CreateAnimalRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AnimalRegistrationService {

    private final AnimalRegistrationRepository repository;
    private final AnimalEventService animalEventService;
    private final PeerProperties peerProperties;

    public AnimalRegistrationService(
            AnimalRegistrationRepository repository,
            AnimalEventService animalEventService,
            PeerProperties peerProperties) {
        this.repository = repository;
        this.animalEventService = animalEventService;
        this.peerProperties = peerProperties;
    }

    public AnimalRegistration register(CreateAnimalRequest request) {
        AnimalRegistration animal = new AnimalRegistration(
                request.registrationNumber(),
                request.date(),
                request.weight(),
                request.origin().trim()
        );

        AnimalRegistration savedAnimal = repository.save(animal);

        if (peerProperties.id().equals("station1")) {
            for (String peer : peerProperties.nodes()) {
                animalEventService.publishAnimalRegistered(peer, savedAnimal);
            }
        }

        return savedAnimal;
    }

    public AnimalRegistration register(AnimalRegistration animal) {
        return repository.save(animal);
    }

    public AnimalRegistration getByRegistrationNumber(int registrationNumber) {
        return repository.findByRegistrationNumber(registrationNumber)
                .orElseThrow(() -> new AnimalNotFoundException(registrationNumber));
    }

    public List<AnimalRegistration> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    public List<AnimalRegistration> getByOrigin(String origin) {
        return repository.findByOrigin(origin);
    }
}