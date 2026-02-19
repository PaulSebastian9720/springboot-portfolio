package monolith.blogs.api_blogs.dto.response;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        String email,
        boolean enabled,
        Set<String> roles,
        LocalDateTime createdAt) {
}
