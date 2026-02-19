package monolith.blogs.api_blogs.service.impl;

import monolith.blogs.api_blogs.domain.entity.Profile;
import monolith.blogs.api_blogs.domain.entity.Role;
import monolith.blogs.api_blogs.domain.entity.User;
import monolith.blogs.api_blogs.domain.enums.RoleName;
import monolith.blogs.api_blogs.dto.request.LoginRequest;
import monolith.blogs.api_blogs.dto.request.RegisterRequest;
import monolith.blogs.api_blogs.dto.response.AuthResponse;
import monolith.blogs.api_blogs.exception.ResourceAlreadyExistsException;
import monolith.blogs.api_blogs.exception.ResourceNotFoundException;
import monolith.blogs.api_blogs.repository.ProfileRepository;
import monolith.blogs.api_blogs.repository.RoleRepository;
import monolith.blogs.api_blogs.repository.UserRepository;
import monolith.blogs.api_blogs.security.JwtTokenProvider;
import monolith.blogs.api_blogs.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        String token = jwtTokenProvider.generateToken(authentication);
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", request.username()));

        Set<String> roles = user.getRoles().stream()
                .map(r -> r.getName().name())
                .collect(Collectors.toSet());

        return AuthResponse.of(token, user.getUsername(), user.getEmail(), roles);
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResourceAlreadyExistsException("Username already taken: " + request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistsException("Email already in use: " + request.email());
        }

        Role clientRole = roleRepository.findByName(RoleName.ROLE_CLIENT)
                .orElseThrow(() -> new ResourceNotFoundException("Default role not found. Run data initializer first."));

        Set<Role> roles = new HashSet<>();
        roles.add(clientRole);

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .roles(roles)
                .build();

        userRepository.save(user);

        Profile profile = Profile.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .user(user)
                .build();

        profileRepository.save(profile);

        String token = jwtTokenProvider.generateToken(user.getUsername());
        Set<String> roleNames = roles.stream()
                .map(r -> r.getName().name())
                .collect(Collectors.toSet());

        return AuthResponse.of(token, user.getUsername(), user.getEmail(), roleNames);
    }
}
