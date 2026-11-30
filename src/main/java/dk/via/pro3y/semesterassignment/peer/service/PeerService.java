package dk.via.pro3y.semesterassignment.peer.service;

import dk.via.pro3y.semesterassignment.peer.PeerProperties;
import dk.via.pro3y.semesterassignment.peer.PeerStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class PeerService {

    private final RestClient restClient;
    private final PeerProperties peerProperties;

    public PeerService(PeerProperties peerProperties) {
        this.restClient = RestClient.create();
        this.peerProperties = peerProperties;
    }

    public PeerStatus getPeerStatus(String peerAddress) {
        return restClient.get()
                .uri(peerAddress + "/api/peer/status")
                .retrieve()
                .body(PeerStatus.class);
    }

    public List<PeerStatus> getAllPeerStatuses() {
        List<PeerStatus> statuses = new ArrayList<>();

        for (String peer : peerProperties.nodes()) {
            try {
                statuses.add(getPeerStatus(peer));
            } catch (Exception e) {
                System.out.println("Could not contact peer: " + peer);
            }
        }

        return statuses;
    }
}