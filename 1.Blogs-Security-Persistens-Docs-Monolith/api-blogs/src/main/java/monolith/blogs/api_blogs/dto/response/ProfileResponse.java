package monolith.blogs.api_blogs.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record ProfileResponse(
        UUID id,
        String firstName,
        String lastName,
        String bio,
        String avatarUrl,
        String username,
        String email,
        LocalDateTime createdAt) {
}
