package io.github.dougbt.gymtracker.application.service;

import io.github.dougbt.gymtracker.application.port.in.CreateUserUseCase;
import io.github.dougbt.gymtracker.application.port.out.UserRepository;
import io.github.dougbt.gymtracker.domain.user.User;
import io.github.dougbt.gymtracker.domain.user.UserId;
import io.github.dougbt.gymtracker.domain.user.UserRole;

import java.time.Instant;

public class CreateUserService implements CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User execute(String email, String password, UserRole role) {
        User user = new User(
                UserId.generate(),
                email,
                password,
                role,
                Instant.now()
        );

        return userRepository.save(user);

    }
}
