package dev.volkus.rxorders.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * @author Vladimir Kazakov
 */
public record UserResponseDto(String name, String login,String role) {}
