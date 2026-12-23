package com.pryanya.mod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;

import java.util.ArrayList;
import java.util.List;

public class PryanyaHudOverlay {
    public static void render(DrawContext context, float tickDelta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.options.hudHidden) return;

        if (PryanyaConfig.hudEnabled) {
            context.fill(8, 8, 128, 26, 0xB018181B);
            context.drawTextWithShadow(client.textRenderer, "PryanyaMod 1.21.4", 14, 13, 0xF59E0B);
        }

        if (PryanyaConfig.staffList) {
            renderStaffList(context, client);
        }

        if (PryanyaConfig.targetHud) {
            renderTargetHud(context, client);
        }
    }

    private static void renderStaffList(DrawContext context, MinecraftClient client) {
        if (client.getNetworkHandler() == null) return;
        List<String> staff = new ArrayList<>();
        for (PlayerListEntry entry : client.getNetworkHandler().getPlayerList()) {
            String name = entry.getProfile().getName();
            String lower = name.toLowerCase();
            if (lower.contains("admin") || lower.contains("mod") || lower.contains("helper") || lower.contains("staff")) {
                staff.add(name);
            }
        }
        int x = 8;
        int y = 34;
        int h = 16 + staff.size() * 12;
        context.fill(x, y, x + 135, y + h, 0x9918181B);
        context.drawTextWithShadow(client.textRenderer, "Staff (" + staff.size() + ")", x + 6, y + 4, 0xE4E4E7);
        int row = 0;
        for (String s : staff) {
            context.drawTextWithShadow(client.textRenderer, "• " + s, x + 8, y + 16 + row * 12, 0xA1A1AA);
            row++;
        }
    }

    private static void renderTargetHud(DrawContext context, MinecraftClient client) {
        if (!(client.crosshairTarget instanceof EntityHitResult hit)) return;
        if (!(hit.getEntity() instanceof LivingEntity target)) return;

        int w = client.getWindow().getScaledWidth();
        int h = client.getWindow().getScaledHeight();
        int x = w / 2 + 14;
        int y = h / 2 - 18;

        context.fill(x, y, x + 146, y + 42, 0xCC18181B);
        context.drawBorder(x, y, 146, 42, 0xFF3B82F6);

        String name = target.getName().getString();
        context.drawTextWithShadow(client.textRenderer, name, x + 8, y + 6, 0xFFFFFF);

        float hp = MathHelper.clamp(target.getHealth() / Math.max(1f, target.getMaxHealth()), 0f, 1f);
        context.fill(x + 8, y + 20, x + 138, y + 27, 0xFF27272A);
        context.fill(x + 8, y + 20, x + 8 + (int) (130 * hp), y + 27, 0xFF3B82F6);

        float dist = client.player.distanceTo(target);
        String extra = (target instanceof PlayerEntity ? "Player " : "") + String.format("%.1fm", dist);
        context.drawTextWithShadow(client.textRenderer, extra, x + 8, y + 30, 0xA1A1AA);
    }
}
