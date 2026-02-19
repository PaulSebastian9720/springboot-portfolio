package monolith.blogs.api_blogs.config;

import monolith.blogs.api_blogs.domain.entity.Profile;
import monolith.blogs.api_blogs.domain.entity.Role;
import monolith.blogs.api_blogs.domain.entity.User;
import monolith.blogs.api_blogs.domain.enums.RoleName;
import monolith.blogs.api_blogs.repository.ProfileRepository;
import monolith.blogs.api_blogs.repository.RoleRepository;
import monolith.blogs.api_blogs.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedRoles();
        seedUsers();
    }

    private void seedRoles() {
        Arrays.stream(RoleName.values()).forEach(roleName -> {
            if (!roleRepository.existsByName(roleName)) {
                roleRepository.save(Role.builder().name(roleName).build());
                log.info("Role created: {}", roleName);
            }
        });
    }

    private void seedUsers() {
        createUserIfNotExists("admin",    "admin@apiblog.com",    "Admin1234",   "Admin",   "System",  RoleName.ROLE_ADMIN);
        createUserIfNotExists("blogger",  "blogger@apiblog.com",  "Blogger1234", "Default", "Blogger", RoleName.ROLE_BLOGGER);
        createUserIfNotExists("client",   "client@apiblog.com",   "Client1234",  "Default", "Client",  RoleName.ROLE_CLIENT);
    }

    private void createUserIfNotExists(String username, String email, String rawPassword,
                                       String firstName, String lastName, RoleName roleName) {
        if (userRepository.existsByUsername(username)) {
            return;
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new IllegalStateException("Role not found: " + roleName));

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        User user = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(rawPassword))
                .roles(roles)
                .build();

        userRepository.save(user);

        Profile profile = Profile.builder()
                .firstName(firstName)
                .lastName(lastName)
                .user(user)
                .build();

        profileRepository.save(profile);

        log.info("Seed user created -> username: '{}' | password: '{}' | role: {}", username, rawPassword, roleName);
    }
}
