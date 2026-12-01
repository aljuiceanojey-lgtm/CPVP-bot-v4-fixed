package com.probot.mixin;

import com.probot.ProBotMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Unique
    private boolean probot$cWasDown;

    @Unique
    private boolean probot$announced;

    @Inject(method = "tick", at = @At("TAIL"))
    private void probot$tick(CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();

        if (client.player == null || client.level == null) {
            probot$announced = false;
            probot$cWasDown = false;
            return;
        }

        if (!probot$announced) {
            client.player.displayClientMessage(
                    Component.literal("ProBot loaded! Press C to open the menu."),
                    false
            );
            probot$announced = true;
        }

        long window = GLFW.glfwGetCurrentContext();
        if (window == 0) return;

        boolean cDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_C)
                == GLFW.GLFW_PRESS;

        if (cDown && !probot$cWasDown && client.screen == null) {
            client.setScreen(new ProBotMenu());
        }

        probot$cWasDown = cDown;
    }
}
