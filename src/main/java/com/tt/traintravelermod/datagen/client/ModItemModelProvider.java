package com.tt.traintravelermod.datagen.client;

import com.tt.traintravelermod.ModItems;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, "createtraintraveler", existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.COMPANY_TABLET.get());
    }
}