package com.pryanya.mod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PryanyaScreen extends Screen {
    private final Screen parent;

    public PryanyaScreen(Screen parent) {
        super(Text.literal("PryanyaMod"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 4;

        this.addDrawableChild(ButtonWidget.builder(getToggleText("Fullbright", PryanyaConfig.fullbright), button -> {
            PryanyaConfig.fullbright = !PryanyaConfig.fullbright;
            button.setMessage(getToggleText("Fullbright", PryanyaConfig.fullbright));
        }).dimensions(centerX - 100, y, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("AutoSprint", PryanyaConfig.autoSprint), button -> {
            PryanyaConfig.autoSprint = !PryanyaConfig.autoSprint;
            button.setMessage(getToggleText("AutoSprint", PryanyaConfig.autoSprint));
        }).dimensions(centerX - 100, y + 28, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("HUD", PryanyaConfig.hudEnabled), button -> {
            PryanyaConfig.hudEnabled = !PryanyaConfig.hudEnabled;
            button.setMessage(getToggleText("HUD", PryanyaConfig.hudEnabled));
        }).dimensions(centerX - 100, y + 56, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> this.close())
                .dimensions(centerX - 100, y + 96, 200, 20).build());
    }

    private Text getToggleText(String name, boolean value) {
        return Text.literal(name + ": " + (value ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 4 - 24, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
        }
    }
}
