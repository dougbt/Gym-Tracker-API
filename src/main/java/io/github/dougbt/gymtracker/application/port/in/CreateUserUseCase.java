package io.github.dougbt.gymtracker.application.port.in;

import io.github.dougbt.gymtracker.domain.user.User;
import io.github.dougbt.gymtracker.domain.user.UserRole;

public interface CreateUserUseCase {

    User execute(String email, String password, UserRole role);
}
