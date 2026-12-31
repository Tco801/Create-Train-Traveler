package com.tt.traintravelermod.company;

import java.util.*;

public class CompanyManager {

    private final Map<UUID, Company> companies = new HashMap<>();
    // Carica una compagnia già esistente
    public void addLoadedCompany(Company company) {
        companies.put(company.getId(), company);
    }
    private Runnable onChange = () -> {};

    public void setOnChange(Runnable onChange) {
       this.onChange = onChange;
    }

    private void markChanged() {
        onChange.run();
    }

    // Crea una nuova compagnia
    public Company createCompany(String name, UUID owner) {
        Company company = new Company(
                UUID.randomUUID(),
                name,
                owner
        );

        companies.put(company.getId(), company);
        markChanged();
        return company;
    }

    // Recupera una compagnia tramite ID
    public Optional<Company> getCompany(UUID companyId) {
        return Optional.ofNullable(companies.get(companyId));
    }

    // Recupera le compagnie gestite dal giocatore
    public List<Company> getPlayerCompanies(UUID playerId) {
        return companies.values().stream()
                .filter(company -> company.canManage(playerId))
                .sorted(Comparator.comparing(
                        Company::getName,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .toList();
    }

    // Recupera tutte le compagnie
    public List<Company> getAllCompanies() {
        return List.copyOf(companies.values());
    }

    // Elimina una compagnia
    public boolean deleteCompany(UUID companyId, UUID playerId) {
        Company company = companies.get(companyId);

        if (company == null || !company.isOwner(playerId)) {
            return false;
        }

        companies.remove(companyId);
        markChanged();
        return true;
        }
}