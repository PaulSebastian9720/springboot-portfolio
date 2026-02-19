package monolith.blogs.api_blogs.repository;

import monolith.blogs.api_blogs.domain.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, UUID> {

    Page<Comment> findByBlogIdAndParentCommentIsNull(UUID blogId, Pageable pageable);
    Page<Comment> findByAuthorId(UUID authorId, Pageable pageable);
    Page<Comment> findByBlogId(UUID blogId, Pageable pageable);
}
