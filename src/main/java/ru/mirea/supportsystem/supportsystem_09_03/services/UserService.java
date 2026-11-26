package ru.mirea.supportsystem.supportsystem_09_03.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.supportsystem.supportsystem_09_03.models.User;
import ru.mirea.supportsystem.supportsystem_09_03.repositories.UserRepository;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
