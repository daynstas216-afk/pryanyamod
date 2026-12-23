package com.pryanya.mod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class PryanyaTitleBackground {
    private static final Identifier[] SLIDES = {
        Identifier.of("pryanyamod", "textures/gui/pryanya_1.png"),
        Identifier.of("pryanyamod", "textures/gui/pryanya_2.png"),
        Identifier.of("pryanyamod", "textures/gui/pryanya_3.png")
    };

    public static void render(DrawContext context, int width, int height) {
        if (!PryanyaConfig.pryanyaTitleBg) return;

        long seconds = System.currentTimeMillis() / 1000L;
        int index = (int) ((seconds / 5L) % SLIDES.length);

        context.drawTexture(SLIDES[index], 0, 0, 0, 0, width, height, width, height);
        context.fill(0, 0, width, height, 0x66111216);
    }
}
