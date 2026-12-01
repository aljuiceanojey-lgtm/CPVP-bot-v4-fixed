package com.probot;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ProBotMenu extends Screen {
    private static boolean cpvpEnabled = false;
    private static boolean crystalEnabled = false;

    public ProBotMenu() {
        super(Component.literal("ProBot Menu"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 110;
        int y = this.height / 2 - 35;

        this.addRenderableWidget(Button.builder(
                label("Auto CPVP BOT", cpvpEnabled),
                button -> {
                    cpvpEnabled = !cpvpEnabled;
                    button.setMessage(label("Auto CPVP BOT", cpvpEnabled));
                }
        ).bounds(x, y, 220, 20).build());

        this.addRenderableWidget(Button.builder(
                label("Auto CRYSTAL PVP BOT", crystalEnabled),
                button -> {
                    crystalEnabled = !crystalEnabled;
                    button.setMessage(label("Auto CRYSTAL PVP BOT", crystalEnabled));
                }
        ).bounds(x, y + 25, 220, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Done"),
                button -> this.onClose()
        ).bounds(x, y + 55, 220, 20).build());
    }

    private static Component label(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
