package com.jeanelbeainy.userregistration.mappers;

import com.jeanelbeainy.userregistration.models.AppUser;
import com.jeanelbeainy.userregistration.models.RegisterDto;
import com.jeanelbeainy.userregistration.models.UpdateUserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    AppUser toEntity(RegisterDto registerDto);
    void updateEntity(@MappingTarget AppUser user, UpdateUserRequest updateUserRequest);
}
