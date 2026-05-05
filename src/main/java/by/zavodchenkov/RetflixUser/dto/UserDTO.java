package by.zavodchenkov.RetflixUser.dto;

import java.util.List;

public record UserDTO(
        String login,
        List<RoleDTO> roles) {
}
