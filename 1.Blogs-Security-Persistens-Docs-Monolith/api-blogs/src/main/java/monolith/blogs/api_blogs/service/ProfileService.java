package monolith.blogs.api_blogs.service;

import monolith.blogs.api_blogs.dto.response.ProfileResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProfileService {
    Page<ProfileResponse> findAll(String firstName, String lastName, Pageable pageable);
    ProfileResponse findById(UUID id);
    ProfileResponse findByUserId(UUID userId);
}
