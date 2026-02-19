package monolith.blogs.api_blogs.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import monolith.blogs.api_blogs.dto.response.ApiResponse;
import monolith.blogs.api_blogs.dto.response.ProfileResponse;
import monolith.blogs.api_blogs.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Profiles", description = "Profile management")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @Operation(summary = "Get all profiles with filters and pagination")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<ProfileResponse>>> findAll(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @ParameterObject @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(profileService.findAll(firstName, lastName, pageable)));
    }

    @Operation(summary = "Get profile by ID")
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<ProfileResponse>> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(profileService.findById(id)));
    }

    @Operation(summary = "Get profile by user ID")
    @GetMapping("/user/{userId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<ProfileResponse>> findByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(ApiResponse.ok(profileService.findByUserId(userId)));
    }
}
