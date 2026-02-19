package monolith.blogs.api_blogs.mapper;

import monolith.blogs.api_blogs.domain.entity.Profile;
import monolith.blogs.api_blogs.dto.response.ProfileResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "email", source = "user.email")
    ProfileResponse toResponse(Profile profile);
}
