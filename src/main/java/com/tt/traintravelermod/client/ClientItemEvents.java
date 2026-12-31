package com.tt.traintravelermod.client;

import com.tt.traintravelermod.ModItems;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(
        modid = "createtraintraveler",
        value = Dist.CLIENT
)
public class ClientItemEvents {

    @SubscribeEvent
    public static void onRightClickItem(
            PlayerInteractEvent.RightClickItem event
    ) {
        if (!event.getLevel().isClientSide()) {
            return;
        }

        if (event.getItemStack().is(ModItems.COMPANY_TABLET.get())) {
            ClientScreenHandler.openCompanyTablet();
        }
    }
}