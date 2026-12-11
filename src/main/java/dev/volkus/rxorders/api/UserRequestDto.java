package dev.volkus.rxorders.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

/**
 * @author Vladimir Kazakov
 */
@NoArgsConstructor
@Getter
@ToString
public class UserRequestDto {
        @NotBlank(message = "Пустое значение имени")
        @Size(max = 255)
        private String name;

        @NotBlank(message = "Пустое значение логин")
        @Size(max = 255)
        private String login;

        @NotBlank(message = "Пустое значение пароль")
        @Size(max = 255)
        private String password;

        @NotBlank(message = "Пустое значение роль")
        @Size(max = 255)
        private String role;
}
