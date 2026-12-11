package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.User;
import org.springframework.data.repository.CrudRepository;



import java.util.List;
import java.util.Optional;

/**
 * @author Vladimir Kazakov
 */
public interface UsersRepository extends CrudRepository<User, Integer> {
    Optional<User> findUserByLogin(String login);
    boolean existsByLogin(String login);
}
