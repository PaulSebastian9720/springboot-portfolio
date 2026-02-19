package monolith.blogs.api_blogs.specification;

import monolith.blogs.api_blogs.domain.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {

    private UserSpecification() {}

    public static Specification<User> withFilters(String username, String email, Boolean enabled) {
        return Specification
                .where(usernameContains(username))
                .and(emailContains(email))
                .and(isEnabled(enabled));
    }

    private static Specification<User> usernameContains(String username) {
        return (root, query, cb) -> username == null || username.isBlank() ? null
                : cb.like(cb.lower(root.get("username")), "%" + username.toLowerCase() + "%");
    }

    private static Specification<User> emailContains(String email) {
        return (root, query, cb) -> email == null || email.isBlank() ? null
                : cb.like(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%");
    }

    private static Specification<User> isEnabled(Boolean enabled) {
        return (root, query, cb) -> enabled == null ? null
                : cb.equal(root.get("enabled"), enabled);
    }
}
