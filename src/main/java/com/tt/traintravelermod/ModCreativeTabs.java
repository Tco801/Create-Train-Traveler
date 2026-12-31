package com.tt.traintravelermod;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(
                    Registries.CREATIVE_MODE_TAB,
                    "createtraintraveler"
            );
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TRAIN_TRAVELER_TAB =
        CREATIVE_TABS.register("train_traveler", () ->
                CreativeModeTab.builder()
                        .title(Component.literal("Create: Train Traveler"))
                        .icon(() -> ModItems.COMPANY_TABLET.get().getDefaultInstance())
                        .displayItems((parameters, output) -> {
                            output.accept(ModItems.COMPANY_TABLET.get());
                        })
                        .build()
        );

}
