package monolith.blogs.api_blogs.specification;

import monolith.blogs.api_blogs.domain.entity.Blog;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public class BlogSpecification {

    private BlogSpecification() {}

    public static Specification<Blog> withFilters(String title, Boolean published, UUID authorId) {
        return Specification
                .where(titleContains(title))
                .and(isPublished(published))
                .and(byAuthor(authorId));
    }

    private static Specification<Blog> titleContains(String title) {
        return (root, query, cb) -> title == null || title.isBlank() ? null
                : cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%");
    }

    private static Specification<Blog> isPublished(Boolean published) {
        return (root, query, cb) -> published == null ? null
                : cb.equal(root.get("published"), published);
    }

    private static Specification<Blog> byAuthor(UUID authorId) {
        return (root, query, cb) -> authorId == null ? null
                : cb.equal(root.get("author").get("id"), authorId);
    }
}
