package monolith.blogs.api_blogs.service.impl;

import monolith.blogs.api_blogs.dto.response.ProfileResponse;
import monolith.blogs.api_blogs.exception.ResourceNotFoundException;
import monolith.blogs.api_blogs.mapper.ProfileMapper;
import monolith.blogs.api_blogs.repository.ProfileRepository;
import monolith.blogs.api_blogs.service.ProfileService;
import monolith.blogs.api_blogs.specification.ProfileSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<ProfileResponse> findAll(String firstName, String lastName, Pageable pageable) {
        return profileRepository.findAll(ProfileSpecification.withFilters(firstName, lastName), pageable)
                .map(profileMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponse findById(UUID id) {
        return profileRepository.findById(id)
                .map(profileMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", "id", id));
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponse findByUserId(UUID userId) {
        return profileRepository.findByUserId(userId)
                .map(profileMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Profile", "userId", userId));
    }
}
