package com.javarush.finalproject.mapper;

import com.javarush.finalproject.model.user.Role;
import com.javarush.finalproject.model.user.User;
import com.javarush.finalproject.model.user.UserIn;
import com.javarush.finalproject.model.user.UserOut;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserDto {

    @Mapping(target = "role",
            source = "role",
            qualifiedByName = "roleToString")
    UserOut out(User entity);


    @Mapping(target = "role",
            source = "role",
            qualifiedByName = "stringToRole")
    User in(UserIn inputDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromMappingTarget(@MappingTarget UserOut outEntity, UserIn inputDto);

    @Named("roleToString")
    default String roleToString(Role role) {
        return role == null ? null : role.name().toLowerCase();
    }

    @Named("stringToRole")
    default String stringToRole(String stringRole) {
        return stringRole == null ? null : Role.valueOf(stringRole.toUpperCase()).name();
    }
}
