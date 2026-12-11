package dev.vault.auth;

import jakarta.ws.rs.Path;

@Path("/auth")
public class AuthResource {

    private final AuthService service;

    public AuthResource(AuthService service) {
        this.service = service;
    }
}
