package io.github.dougbt.gymtracker.domain.user;

import java.time.Instant;

public class User {

    private final UserId id;
    private final String email;
    private final String passwordHash;
    private final UserRole userRole;
    private final Instant createdAt;

    public User(
            UserId id,
            String email,
            String passwordHash,
            UserRole role,
            Instant createdAt
    ) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.userRole = role;
        this.createdAt = createdAt;
    }
}
