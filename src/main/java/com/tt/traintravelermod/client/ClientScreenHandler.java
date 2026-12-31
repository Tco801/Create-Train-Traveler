package com.tt.traintravelermod.client;

import com.tt.traintravelermod.client.screen.CompanySelectionScreen;
import net.minecraft.client.Minecraft;

public class ClientScreenHandler {

    public static void openCompanyTablet() {
        Minecraft minecraft = Minecraft.getInstance();

        minecraft.execute(() -> {
            minecraft.setScreen(new CompanySelectionScreen());
        });
    }
}