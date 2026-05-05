
package by.zavodchenkov.RetflixUser.controller;

import by.zavodchenkov.RetflixUser.dto.CredentialsDTO;
import by.zavodchenkov.RetflixUser.dto.UserDTO;
import by.zavodchenkov.RetflixUser.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*" ,methods = {RequestMethod.OPTIONS, RequestMethod.POST})
@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/registration")
    public void registration(@RequestBody UserDTO userDTO) {
        userService.registration(userDTO);
    }

    @PostMapping ("/login")
    public UserDTO login(@RequestBody CredentialsDTO credentialsDTO) {
        return userService.login(credentialsDTO);
    }
}
