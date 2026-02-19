package monolith.blogs.api_blogs.dto.response;

import java.util.Set;

public record AuthResponse(
        String token,
        String tokenType,
        String username,
        String email,
        Set<String> roles) {

    public static AuthResponse of(String token, String username, String email, Set<String> roles) {
        return new AuthResponse(token, "Bearer", username, email, roles);
    }
}
