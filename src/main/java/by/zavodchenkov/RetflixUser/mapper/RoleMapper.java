package by.zavodchenkov.RetflixUser.mapper;

import by.zavodchenkov.RetflixUser.dto.RoleDTO;
import by.zavodchenkov.RetflixUser.entity.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    Role RoleDTOtoRole(RoleDTO roleDTO);

    RoleDTO RoletoRoleDTO(Role role);
}
