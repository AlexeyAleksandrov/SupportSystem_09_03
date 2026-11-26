package ru.mirea.supportsystem.supportsystem_09_03.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mirea.supportsystem.supportsystem_09_03.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}