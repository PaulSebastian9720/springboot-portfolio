package monolith.blogs.api_blogs.specification;

import monolith.blogs.api_blogs.domain.entity.Profile;
import org.springframework.data.jpa.domain.Specification;

public class ProfileSpecification {

    private ProfileSpecification() {}

    public static Specification<Profile> withFilters(String firstName, String lastName) {
        return Specification
                .where(firstNameContains(firstName))
                .and(lastNameContains(lastName));
    }

    private static Specification<Profile> firstNameContains(String firstName) {
        return (root, query, cb) -> firstName == null || firstName.isBlank() ? null
                : cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
    }

    private static Specification<Profile> lastNameContains(String lastName) {
        return (root, query, cb) -> lastName == null || lastName.isBlank() ? null
                : cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
    }
}
