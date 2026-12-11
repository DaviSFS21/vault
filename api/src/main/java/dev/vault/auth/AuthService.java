package dev.vault.auth;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AuthService {

    private final UserRepository users;
    private final PasswordHasher hasher;

    public AuthService(UserRepository users, PasswordHasher hasher) {
        this.users = users;
        this.hasher = hasher;
    }
}
