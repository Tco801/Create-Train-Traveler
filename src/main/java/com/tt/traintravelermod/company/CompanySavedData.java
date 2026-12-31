package com.tt.traintravelermod.company;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.UUID;

public class CompanySavedData extends SavedData {

    private static final String DATA_NAME = "createtraintraveler_companies";

    private final CompanyManager manager = new CompanyManager();

    public CompanyManager getManager() {
        return manager;
    }

    public static CompanySavedData create() {
        return new CompanySavedData();
    }

    public static CompanySavedData load(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        CompanySavedData data = new CompanySavedData();

        ListTag companies = tag.getList("Companies", Tag.TAG_COMPOUND);

        for (int i = 0; i < companies.size(); i++) {
            CompoundTag companyTag = companies.getCompound(i);

            try {
                UUID id = companyTag.getUUID("Id");
                UUID owner = companyTag.getUUID("Owner");
                String name = companyTag.getString("Name");

                Company company = new Company(id, name, owner);
                company.setLogo(companyTag.getString("Logo"));

                ListTag managers = companyTag.getList(
                        "CoManagers",
                        Tag.TAG_COMPOUND
                );

                for (int j = 0; j < managers.size(); j++) {
                    CompoundTag managerTag = managers.getCompound(j);

                    company.addCoManager(
                            managerTag.getUUID("UUID")
                    );
                }

                data.manager.addLoadedCompany(company);

            } catch (Exception ignored) {
                // Ignora eventuali record danneggiati
            }
        }

        return data;
    }

    @Override
    public CompoundTag save(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        ListTag companies = new ListTag();

        for (Company company : manager.getAllCompanies()) {

            CompoundTag companyTag = new CompoundTag();

            companyTag.putUUID("Id", company.getId());
            companyTag.putString("Name", company.getName());
            companyTag.putString("Logo", company.getLogo());
            companyTag.putUUID("Owner", company.getOwner());

            ListTag managers = new ListTag();

            for (UUID managerId : company.getCoManagers()) {
                CompoundTag managerTag = new CompoundTag();
                managerTag.putUUID("UUID", managerId);
                managers.add(managerTag);
            }

            companyTag.put("CoManagers", managers);
            companies.add(companyTag);
        }

        tag.put("Companies", companies);

        return tag;
    }

    public static CompanySavedData get(MinecraftServer server) {

        return server.overworld()
                .getDataStorage()
                .computeIfAbsent(
                        new SavedData.Factory<>(
                                CompanySavedData::create,
                                CompanySavedData::load
                        ),
                        DATA_NAME
                );
    }
}