package com.example.Nfx.Repository;

import com.example.Nfx.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByPin(String pin);
    Optional<User> findByLoveId(String loveId);
}
