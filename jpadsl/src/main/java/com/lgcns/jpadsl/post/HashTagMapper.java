package com.lgcns.jpadsl.post;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostMapper {

    // PostBody → PostBodyDTO
    PostBodyDTO toDTO(PostBody entity);

    // PostBodyDTO → PostBody
    PostBody toEntity(PostBodyDTO dto);

    // Post → PostDTO
    @Mapping(target = "replies", ignore = true)
    PostDTO toDTO(Post entity);

    // PostDTO → Post
    @Mapping(target = "body", ignore = true)
    Post toEntity(PostDTO dto);
}
