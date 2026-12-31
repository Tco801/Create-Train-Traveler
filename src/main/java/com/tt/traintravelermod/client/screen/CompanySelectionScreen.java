package com.tt.traintravelermod.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CompanySelectionScreen extends Screen {

    private int panelX;
    private int panelY;
    private int panelWidth;
    private int panelHeight;

    public CompanySelectionScreen() {
        super(Component.literal("Le tue compagnie"));
    }

    @Override
    protected void init() {
        super.init();

        panelWidth = Math.min(320, width - 30);
        panelHeight = Math.min(220, height - 30);

        panelX = (width - panelWidth) / 2;
        panelY = (height - panelHeight) / 2;

        addRenderableWidget(
                Button.builder(
                        Component.literal("+ Crea compagnia"),
                        button -> {
                            // Funzionalità da implementare
                        }
                )
                .bounds(
                        panelX + 20,
                        panelY + panelHeight - 35,
                        panelWidth - 40,
                        20
                )
                .build()
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {

        // Sfondo del tablet
        graphics.fill(
                panelX,
                panelY,
                panelX + panelWidth,
                panelY + panelHeight,
                0xFF252525
        );

        // Bordo color ottone
        graphics.renderOutline(
                panelX,
                panelY,
                panelWidth,
                panelHeight,
                0xFFC6A667
        );

        // Titolo
        graphics.drawCenteredString(
                font,
                "Le tue compagnie",
                width / 2,
                panelY + 15,
                0xFFFFFFFF
        );

        // Sottotitolo
        graphics.drawCenteredString(
                font,
                "Seleziona una compagnia da gestire",
                width / 2,
                panelY + 35,
                0xFFAAAAAA
        );

        // Messaggio temporaneo
        graphics.drawCenteredString(
                font,
                "Nessuna compagnia disponibile",
                width / 2,
                panelY + 95,
                0xFFCCCCCC
        );
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
