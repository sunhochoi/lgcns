package com.lgcns.pipeline.user;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roleNames", expression = "java(user.getRoles().stream().map(Enum::name).toList())")
        // @Mapping(target = "passwd", ignore = true) 여기서 지우고, 나중에 UserDTO 상단에 JsonIgnoreProperties 추가
    UserDTO toDTO(User user);

    @Mapping(target = "roles", ignore = true)
    User toEntity(UserDTO dto);

    @Mapping(target = "roles", ignore = true)
    User toEntity(UserRegistDTO dto);

}
