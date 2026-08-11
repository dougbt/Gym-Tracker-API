package io.github.dougbt.gymtracker.application.port.out;

import io.github.dougbt.gymtracker.domain.user.User;

public interface UserRepository {

    User save(User user);
}
