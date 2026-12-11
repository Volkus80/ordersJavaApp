package dev.volkus.rxorders.services;

import dev.volkus.rxorders.api.*;
import dev.volkus.rxorders.dto.UserRoleRepository;
import dev.volkus.rxorders.dto.UsersRepository;
import dev.volkus.rxorders.models.User;
import dev.volkus.rxorders.models.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import java.util.List;
import java.util.Optional;

/**
 * @author Vladimir Kazakov
 */

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UsersRepository usersRepository;
    private final UserRoleRepository userRoleRepository;

    public User findUserById(Integer id) {
        return usersRepository.findById(id).orElseThrow(() -> new UserNotExistsException("Пользователь не существует"));
    }

    public User findUserByLogin(String login) {
        return usersRepository.findUserByLogin(login).orElseThrow(() -> new UserNotExistsException("Пользователь не существует"));
    }

    @Transactional
    public User createUser(UserRequestDto userRequestDto, BindingResult bindingResult) {
        System.out.println("Binding result = " + bindingResult);
        if(bindingResult.hasErrors()) {
            final List<ObjectError> errors = bindingResult.getAllErrors();
            String errorMessage = errors.stream()
                                    .map(ObjectError::getDefaultMessage)
                    .reduce("", (acc, message) -> acc.isEmpty() ? message : acc + " " + message);
            throw new UserNotCreatedException(errorMessage);
        }

        if(usersRepository.existsByLogin(userRequestDto.getLogin())) {
            throw new UserExistsException("Пользователь уже существует");
        }

        UserRole role = userRoleRepository.findByName(userRequestDto.getRole())
                .orElseThrow(() -> new UserRoleNotExistException("Не существующая роль пользователя"));

        User newUser = User.builder()
                .name(userRequestDto.getName())
                .roleRef(role)
                .login(userRequestDto.getLogin())
                .passHash(userRequestDto.getPassword())
                .build();
        return usersRepository.save(newUser);
    }
}
