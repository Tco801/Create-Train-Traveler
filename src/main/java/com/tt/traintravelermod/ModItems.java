package com.tt.traintravelermod;

import com.tt.traintravelermod.item.CompanyTabletItem;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.bus.api.IEventBus;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("createtraintraveler");

    public static final DeferredItem<Item> COMPANY_TABLET =
            ITEMS.register("company_tablet",
                    () -> new CompanyTabletItem(
                            new Item.Properties().stacksTo(1)
                    ));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}