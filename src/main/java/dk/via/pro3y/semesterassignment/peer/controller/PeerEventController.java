package dk.via.pro3y.semesterassignment.peer.controller;

import dk.via.pro3y.semesterassignment.peer.PeerEvent;
import dk.via.pro3y.semesterassignment.peer.service.PeerEventService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/peer/events")
public class PeerEventController {

    private final PeerEventService peerEventService;

    public PeerEventController(PeerEventService peerEventService) {
        this.peerEventService = peerEventService;
    }

    @PostMapping
    public void receiveEvent(@RequestBody PeerEvent event) {
        peerEventService.receiveEvent(event);
    }
}