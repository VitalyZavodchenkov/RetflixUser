package by.zavodchenkov.RetflixUser.mapper;

import by.zavodchenkov.RetflixUser.dto.UserDTO;
import by.zavodchenkov.RetflixUser.entity.User;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring",uses = {RoleMapper.class})
public interface UserMapper {

    User userDTOtoUser(UserDTO userDTO);

    UserDTO usertoUserDTO(User user);
}
