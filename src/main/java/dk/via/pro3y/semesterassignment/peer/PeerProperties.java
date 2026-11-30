package dk.via.pro3y.semesterassignment.peer;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "peer")
public record PeerProperties(
        String id,
        List<String> nodes
) {
}
