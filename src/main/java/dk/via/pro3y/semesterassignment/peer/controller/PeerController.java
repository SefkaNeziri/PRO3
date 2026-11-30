package dk.via.pro3y.semesterassignment.peer.controller;

import dk.via.pro3y.semesterassignment.peer.PeerProperties;
import dk.via.pro3y.semesterassignment.peer.service.PeerService;
import dk.via.pro3y.semesterassignment.peer.PeerStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/peer")
public class PeerController {

    private final PeerProperties peerProperties;
    private final PeerService peerService;

    public PeerController(PeerProperties peerProperties, PeerService peerService) {
        this.peerProperties = peerProperties;
        this.peerService = peerService;
    }

    @GetMapping("/status")
    public PeerStatus getStatus() {
        return new PeerStatus(
                peerProperties.id(),
                peerProperties.nodes()
        );
    }

    @GetMapping("/check")
    public PeerStatus checkPeer(@RequestParam String address) {
        return peerService.getPeerStatus(address);
    }

    @GetMapping("/check-all")
    public List<PeerStatus> checkAllPeers() {
        return peerService.getAllPeerStatuses();
    }
}