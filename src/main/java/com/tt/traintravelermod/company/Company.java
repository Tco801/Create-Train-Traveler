package com.tt.traintravelermod.company;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Company {

    private final UUID id;
    private String name;
    private String logo;
    private UUID owner;
    private final Set<UUID> coManagers;

    public Company(UUID id, String name, UUID owner) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.logo = "";
        this.coManagers = new HashSet<>();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLogo() {
        return logo;
    }

    public UUID getOwner() {
        return owner;
    }

    public Set<UUID> getCoManagers() {
        return Set.copyOf(coManagers);
    }

    public boolean canManage(UUID playerId) {
        return owner.equals(playerId)
                || coManagers.contains(playerId);
    }

    public boolean isOwner(UUID playerId) {
        return owner.equals(playerId);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void addCoManager(UUID playerId) {
        if (!owner.equals(playerId)) {
            coManagers.add(playerId);
        }
    }

    public void removeCoManager(UUID playerId) {
        coManagers.remove(playerId);
    }
}