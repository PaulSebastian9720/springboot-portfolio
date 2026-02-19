package monolith.blogs.api_blogs.repository;

import monolith.blogs.api_blogs.domain.entity.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface BlogRepository extends JpaRepository<Blog, UUID>, JpaSpecificationExecutor<Blog> {
    Optional<Blog> findBySlug(String slug);
    boolean existsBySlug(String slug);
}
