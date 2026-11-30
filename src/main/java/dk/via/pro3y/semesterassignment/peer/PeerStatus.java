package dk.via.pro3y.semesterassignment.peer;

import java.util.List;

public record PeerStatus(
        String peerId,
        List<String> peers
) {
}