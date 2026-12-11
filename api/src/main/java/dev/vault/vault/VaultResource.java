package dev.vault.vault;

import jakarta.ws.rs.Path;

@Path("/vault/items")
public class VaultResource {

    private final VaultService service;

    public VaultResource(VaultService service) {
        this.service = service;
    }
}
