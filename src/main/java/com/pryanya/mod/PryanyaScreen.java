package com.pryanya.mod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class PryanyaScreen extends Screen {
    private enum Tab {
        VISUAL("Визуал"),
        INTERFACE("Интерфейс"),
        UTILITIES("Утилиты");

        final String label;
        Tab(String label) { this.label = label; }
    }

    private record ModuleEntry(String title, Tab tab, BooleanSupplier getter, Runnable toggle) {}

    private final Screen parent;
    private Tab currentTab = Tab.VISUAL;
    private TextFieldWidget searchField;
    private int scrollOffset = 0;
    private final List<ModuleEntry> modules = new ArrayList<>();

    public PryanyaScreen() {
        this(null);
    }

    public PryanyaScreen(Screen parent) {
        super(Text.literal("PryanyaMod ClickGUI"));
        this.parent = parent;
        initModules();
    }

    private void initModules() {
        // Визуал
        modules.add(new ModuleEntry("Полная яркость", Tab.VISUAL, () -> PryanyaConfig.fullbright, () -> PryanyaConfig.fullbright = !PryanyaConfig.fullbright));
        modules.add(new ModuleEntry("Обводка блока", Tab.VISUAL, () -> PryanyaConfig.blockOutline, () -> PryanyaConfig.blockOutline = !PryanyaConfig.blockOutline));
        modules.add(new ModuleEntry("Кастомный туман", Tab.VISUAL, () -> PryanyaConfig.customFog, () -> PryanyaConfig.customFog = !PryanyaConfig.customFog));
        modules.add(new ModuleEntry("Эффект приземления", Tab.VISUAL, () -> PryanyaConfig.landingEffect, () -> PryanyaConfig.landingEffect = !PryanyaConfig.landingEffect));
        modules.add(new ModuleEntry("Элитра-шлейф", Tab.VISUAL, () -> PryanyaConfig.elytraTrail, () -> PryanyaConfig.elytraTrail = !PryanyaConfig.elytraTrail));
        modules.add(new ModuleEntry("След эффектов", Tab.VISUAL, () -> PryanyaConfig.effectTrail, () -> PryanyaConfig.effectTrail = !PryanyaConfig.effectTrail));
        modules.add(new ModuleEntry("Фон пряни в меню", Tab.VISUAL, () -> PryanyaConfig.pryanyaTitleBg, () -> PryanyaConfig.pryanyaTitleBg = !PryanyaConfig.pryanyaTitleBg));
        modules.add(new ModuleEntry("Шейдеры рук", Tab.VISUAL, () -> PryanyaConfig.handShaders, () -> PryanyaConfig.handShaders = !PryanyaConfig.handShaders));
        modules.add(new ModuleEntry("ESP", Tab.VISUAL, () -> PryanyaConfig.esp, () -> PryanyaConfig.esp = !PryanyaConfig.esp));
        modules.add(new ModuleEntry("Низкий огонь", Tab.VISUAL, () -> PryanyaConfig.lowFire, () -> PryanyaConfig.lowFire = !PryanyaConfig.lowFire));
        modules.add(new ModuleEntry("Анимации", Tab.VISUAL, () -> PryanyaConfig.animations, () -> PryanyaConfig.animations = !PryanyaConfig.animations));
        modules.add(new ModuleEntry("Динамический свет", Tab.VISUAL, () -> PryanyaConfig.dynamicLight, () -> PryanyaConfig.dynamicLight = !PryanyaConfig.dynamicLight));
        modules.add(new ModuleEntry("Плавание (анимация)", Tab.VISUAL, () -> PryanyaConfig.swimAnimation, () -> PryanyaConfig.swimAnimation = !PryanyaConfig.swimAnimation));
        modules.add(new ModuleEntry("Индикатор урона", Tab.VISUAL, () -> PryanyaConfig.damageIndicator, () -> PryanyaConfig.damageIndicator = !PryanyaConfig.damageIndicator));

        // Интерфейс
        modules.add(new ModuleEntry("HUD оверлей", Tab.INTERFACE, () -> PryanyaConfig.hudEnabled, () -> PryanyaConfig.hudEnabled = !PryanyaConfig.hudEnabled));
        modules.add(new ModuleEntry("Target HUD", Tab.INTERFACE, () -> PryanyaConfig.targetHud, () -> PryanyaConfig.targetHud = !PryanyaConfig.targetHud));
        modules.add(new ModuleEntry("Staff List", Tab.INTERFACE, () -> PryanyaConfig.staffList, () -> PryanyaConfig.staffList = !PryanyaConfig.staffList));
        modules.add(new ModuleEntry("Цели друзей", Tab.INTERFACE, () -> PryanyaConfig.friendTargets, () -> PryanyaConfig.friendTargets = !PryanyaConfig.friendTargets));
        modules.add(new ModuleEntry("Скрыть игроков", Tab.INTERFACE, () -> PryanyaConfig.hidePlayers, () -> PryanyaConfig.hidePlayers = !PryanyaConfig.hidePlayers));

        // Утилиты
        modules.add(new ModuleEntry("AutoSprint", Tab.UTILITIES, () -> PryanyaConfig.autoSprint, () -> PryanyaConfig.autoSprint = !PryanyaConfig.autoSprint));
        modules.add(new ModuleEntry("AutoRespawn", Tab.UTILITIES, () -> PryanyaConfig.autoRespawn, () -> PryanyaConfig.autoRespawn = !PryanyaConfig.autoRespawn));
        modules.add(new ModuleEntry("FastEat", Tab.UTILITIES, () -> PryanyaConfig.fastEat, () -> PryanyaConfig.fastEat = !PryanyaConfig.fastEat));
    }

    @Override
    protected void init() {
        int panelW = Math.min(this.width - 40, 620);
        int panelH = Math.min(this.height - 40, 360);
        int px = (this.width - panelW) / 2;
        int py = (this.height - panelH) / 2;

        searchField = new TextFieldWidget(this.textRenderer, px + panelW - 165, py + 42, 148, 18, Text.literal("Поиск"));
        searchField.setPlaceholder(Text.literal("Поиск"));
        this.addSelectableChild(searchField);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x88000000);

        int panelW = Math.min(this.width - 40, 620);
        int panelH = Math.min(this.height - 40, 360);
        int px = (this.width - panelW) / 2;
        int py = (this.height - panelH) / 2;

        context.fill(px, py, px + panelW, py + panelH, 0xF2111216);
        context.drawBorder(px, py, panelW, panelH, 0xFF2B2D36);

        context.fill(px + 14, py + 14, px + 34, py + 34, 0xFF7F1D1D);
        context.drawTextWithShadow(this.textRenderer, "pryanya.pro", px + 42, py + 14, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "FABRIC 1.21.4 • v2.0", px + 42, py + 26, 0x9CA3AF);

        int tabX = px + 16;
        int tabY = py + 46;
        for (Tab tab : Tab.values()) {
            int w = this.textRenderer.getWidth(tab.label) + 12;
            boolean active = tab == currentTab;
            context.drawTextWithShadow(this.textRenderer, tab.label, tabX, tabY + 4, active ? 0xFFFFFF : 0x6B7280);
            if (active) {
                context.fill(tabX, tabY + 16, tabX + w - 12, tabY + 18, 0xFFEF4444);
            }
            tabX += w + 8;
        }

        if (searchField != null) {
            context.fill(searchField.getX(), searchField.getY(), searchField.getX() + searchField.getWidth(), searchField.getY() + searchField.getHeight(), 0xFF18191F);
            context.drawBorder(searchField.getX(), searchField.getY(), searchField.getWidth(), searchField.getHeight(), 0xFF2B2D36);
            searchField.render(context, mouseX, mouseY, delta);
        }

        String query = searchField != null ? searchField.getText().trim().toLowerCase() : "";
        List<ModuleEntry> filtered = new ArrayList<>();
        for (ModuleEntry m : modules) {
            boolean matchesTab = !query.isEmpty() || m.tab == currentTab;
            boolean matchesQuery = query.isEmpty() || m.title.toLowerCase().contains(query);
            if (matchesTab && matchesQuery) filtered.add(m);
        }

        int listTop = py + 72;
        int listBottom = py + panelH - 16;
        int gap = 12;
        int colW = (panelW - 44 - gap) / 2;
        int rowH = 30;
        int rowGap = 8;

        context.enableScissor(px + 16, listTop, px + panelW - 24, listBottom);
        for (int i = 0; i < filtered.size(); i++) {
            ModuleEntry m = filtered.get(i);
            int col = i % 2;
            int row = i / 2;
            int x = px + 16 + col * (colW + gap);
            int y = listTop + row * (rowH + rowGap) - scrollOffset;

            boolean enabled = m.getter.getAsBoolean();
            int cardBg = enabled ? 0xFF2A1417 : 0xFF16171D;
            int cardBorder = enabled ? 0xFF5C1D24 : 0xFF252730;

            context.fill(x, y, x + colW, y + rowH, cardBg);
            context.drawBorder(x, y, colW, rowH, cardBorder);
            context.drawTextWithShadow(this.textRenderer, m.title, x + 12, y + 11, 0xF3F4F6);

            int swW = 28;
            int swH = 14;
            int swX = x + colW - swW - 10;
            int swY = y + (rowH - swH) / 2;
            context.fill(swX, swY, swX + swW, swY + swH, enabled ? 0xFFDC2626 : 0xFF374151);
            int knobX = enabled ? (swX + swW - swH + 2) : (swX + 2);
            context.fill(knobX, swY + 2, knobX + swH - 4, swY + swH - 2, 0xFFFFFFFF);
        }
        context.disableScissor();

        int totalRows = (filtered.size() + 1) / 2;
        int contentH = totalRows * (rowH + rowGap);
        int viewH = listBottom - listTop;
        int maxScroll = Math.max(0, contentH - viewH);
        scrollOffset = MathHelper.clamp(scrollOffset, 0, maxScroll);

        int barX = px + panelW - 12;
        context.fill(barX, listTop, barX + 3, listBottom, 0xFF1F2128);
        if (maxScroll > 0) {
            int thumbH = Math.max(24, (int) ((float) viewH / contentH * viewH));
            int thumbY = listTop + (int) ((float) scrollOffset / maxScroll * (viewH - thumbH));
            context.fill(barX, thumbY, barX + 3, thumbY + thumbH, 0xFFDC2626);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (searchField != null && searchField.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        int panelW = Math.min(this.width - 40, 620);
        int panelH = Math.min(this.height - 40, 360);
        int px = (this.width - panelW) / 2;
        int py = (this.height - panelH) / 2;

        int tabX = px + 16;
        int tabY = py + 46;
        for (Tab tab : Tab.values()) {
            int w = this.textRenderer.getWidth(tab.label) + 12;
            if (mouseX >= tabX && mouseX <= tabX + w && mouseY >= tabY && mouseY <= tabY + 22) {
                currentTab = tab;
                scrollOffset = 0;
                return true;
            }
            tabX += w + 8;
        }

        String query = searchField != null ? searchField.getText().trim().toLowerCase() : "";
        List<ModuleEntry> filtered = new ArrayList<>();
        for (ModuleEntry m : modules) {
            boolean matchesTab = !query.isEmpty() || m.tab == currentTab;
            boolean matchesQuery = query.isEmpty() || m.title.toLowerCase().contains(query);
            if (matchesTab && matchesQuery) filtered.add(m);
        }

        int listTop = py + 72;
        int listBottom = py + panelH - 16;
        int gap = 12;
        int colW = (panelW - 44 - gap) / 2;
        int rowH = 30;
        int rowGap = 8;

        if (mouseY >= listTop && mouseY <= listBottom) {
            for (int i = 0; i < filtered.size(); i++) {
                ModuleEntry m = filtered.get(i);
                int col = i % 2;
                int row = i / 2;
                int x = px + 16 + col * (colW + gap);
                int y = listTop + row * (rowH + rowGap) - scrollOffset;
                if (mouseX >= x && mouseX <= x + colW && mouseY >= y && mouseY <= y + rowH) {
                    m.toggle.run();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollOffset -= (int) (verticalAmount * 24);
        return true;
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
