package com.pryanya.mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class PryanyaMod implements ClientModInitializer {
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.pryanyamod.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.pryanyamod"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (openGuiKey.wasPressed()) {
                client.setScreen(new PryanyaScreen(client.currentScreen));
            }

            if (PryanyaConfig.autoSprint && client.player.input.movementForward > 0 && !client.player.isSneaking()) {
                client.player.setSprinting(true);
            }

            if (PryanyaConfig.fullbright) {
                client.options.getGamma().setValue(15.0);
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (!PryanyaConfig.hudEnabled) return;
            var client = net.minecraft.client.MinecraftClient.getInstance();
            if (client.player == null || client.options.hudHidden) return;

            int x = 8;
            int y = 8;
            drawContext.drawTextWithShadow(client.textRenderer, "PryanyaMod", x, y, 0xFFB85C);
            drawContext.drawTextWithShadow(client.textRenderer,
                    "FB: " + (PryanyaConfig.fullbright ? "ON" : "OFF") +
                            " | Sprint: " + (PryanyaConfig.autoSprint ? "ON" : "OFF"),
                    x, y + 12, 0xFFFFFF);
        });
    }
}
