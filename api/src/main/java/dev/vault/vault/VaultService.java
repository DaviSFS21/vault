package dev.vault.vault;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VaultService {

    private final VaultItemRepository items;

    public VaultService(VaultItemRepository items) {
        this.items = items;
    }
}
