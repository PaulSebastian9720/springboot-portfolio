package monolith.blogs.api_blogs.repository;

import monolith.blogs.api_blogs.domain.entity.Role;
import monolith.blogs.api_blogs.domain.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(RoleName name);
    boolean existsByName(RoleName name);
}
