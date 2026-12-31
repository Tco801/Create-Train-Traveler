package com.tt.traintravelermod.datagen;

import com.tt.traintravelermod.datagen.client.ModItemModelProvider;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(
    modid = "createtraintraveler",
    bus = EventBusSubscriber.Bus.MOD
)
public class ModDataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {

        var generator = event.getGenerator();
        var packOutput = generator.getPackOutput();
        var existingFileHelper = event.getExistingFileHelper();

        generator.addProvider(
            event.includeClient(),
            new ModItemModelProvider(
                packOutput,
                existingFileHelper
            )
        );
    }
}