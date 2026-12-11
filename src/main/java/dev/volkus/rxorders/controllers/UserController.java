package dev.volkus.rxorders.controllers;
import dev.volkus.rxorders.api.UserRequestDto;
import dev.volkus.rxorders.api.UserResponseDto;
import dev.volkus.rxorders.models.User;
import dev.volkus.rxorders.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * @author Vladimir Kazakov
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{login}")
    public UserResponseDto getUser(@PathVariable String login) {
        User user = userService.findUserByLogin(login);
        return  new UserResponseDto(user.getName(), user.getLogin(), user.getRoleName());
    }

    @PostMapping
    public UserResponseDto addUser(@Valid @RequestBody UserRequestDto userRequestDto, BindingResult bindingResult) {
        User user = userService.createUser(userRequestDto, bindingResult);
        return new UserResponseDto(user.getName(), user.getLogin(), user.getRoleName());
    }
}
