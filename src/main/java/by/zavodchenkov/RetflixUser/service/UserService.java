package by.zavodchenkov.RetflixUser.service;

import by.zavodchenkov.RetflixUser.dto.CredentialsDTO;
import by.zavodchenkov.RetflixUser.dto.UserDTO;
import by.zavodchenkov.RetflixUser.entity.User;
import by.zavodchenkov.RetflixUser.mapper.UserMapper;
import by.zavodchenkov.RetflixUser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public void registration(UserDTO userDTO) {
        User user = userMapper.userDTOtoUser(userDTO);
        userRepository.save(user);
    }

    public UserDTO login(CredentialsDTO credentialsDTO) {
        User user = userRepository.findByLoginAndPassword(credentialsDTO.login(),credentialsDTO.password());
        return userMapper.usertoUserDTO(user);
    }
}
