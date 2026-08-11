package io.github.dougbt.gymtracker.domain.user;

import java.util.UUID;

public record UserId(UUID value) {

    public UserId {
        if (value == null)
            throw new NullPointerException("UserId cannot be null");
    }

    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }
}
