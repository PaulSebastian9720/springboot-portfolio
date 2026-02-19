package monolith.blogs.api_blogs.service;

import monolith.blogs.api_blogs.domain.enums.RoleName;
import monolith.blogs.api_blogs.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    Page<UserResponse> findAll(String username, String email, Boolean enabled, Pageable pageable);
    UserResponse findById(UUID id);
    UserResponse findByUsername(String username);
    UserResponse assignRole(UUID userId, RoleName roleName);
    UserResponse removeRole(UUID userId, RoleName roleName);
    void deleteById(UUID id);
}
