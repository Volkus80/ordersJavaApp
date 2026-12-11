package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.UserRole;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface UserRoleRepository extends Repository<UserRole, Integer> {
    Optional<UserRole> findById(Integer id);
    Optional<UserRole> findByName(String name);
}
