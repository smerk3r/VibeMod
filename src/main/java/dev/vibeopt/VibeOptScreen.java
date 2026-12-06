package dev.vibeopt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.net.URI;
import java.awt.Desktop;

public final class VibeOptScreen extends Screen {
    private static final int PANEL_W = 440;
    private static final int PANEL_H = 320;

    public VibeOptScreen() {
        super(Component.literal("VibeOpt"));
    }

    @Override
    protected void init() {
        VibeOptConfig.load();
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;
        int x = left + 22;
        int y = top + 82;
        int w = PANEL_W - 44;

        addRenderableWidget(Button.builder(toggle("Минимум частиц", VibeOptConfig.lowParticles), b -> {
            VibeOptConfig.lowParticles = !VibeOptConfig.lowParticles;
            applyAndRefresh();
        }).bounds(x, y, w, 22).build());

        addRenderableWidget(Button.builder(toggle("Отключить тени мобов", VibeOptConfig.noEntityShadows), b -> {
            VibeOptConfig.noEntityShadows = !VibeOptConfig.noEntityShadows;
            applyAndRefresh();
        }).bounds(x, y + 29, w, 22).build());

        addRenderableWidget(Button.builder(toggle("Отключить облака", VibeOptConfig.noClouds), b -> {
            VibeOptConfig.noClouds = !VibeOptConfig.noClouds;
            applyAndRefresh();
        }).bounds(x, y + 58, w, 22).build());

        addRenderableWidget(Button.builder(toggle("Режим дальней листвы*", VibeOptConfig.distantFoliageMode), b -> {
            VibeOptConfig.distantFoliageMode = !VibeOptConfig.distantFoliageMode;
            VibeOptConfig.save();
            rebuildWidgets();
        }).bounds(x, y + 87, w, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Дальность прорисовки: " + VibeOptConfig.renderDistance + " чанков"), b -> {
            VibeOptConfig.renderDistance = VibeOptConfig.renderDistance >= 20 ? 4 : VibeOptConfig.renderDistance + 2;
            applyAndRefresh();
        }).bounds(x, y + 116, w, 22).build());

        addRenderableWidget(Button.builder(Component.literal("Telegram Channel ↗"), b -> openLink("https://t.me/vibecoderbaza"))
                .bounds(x, top + PANEL_H - 54, 160, 24).build());
        addRenderableWidget(Button.builder(Component.literal("GitHub ↗"), b -> openLink("https://github.com/smerk3r/VibeMod"))
                .bounds(x + 168, top + PANEL_H - 54, 100, 24).build());
        addRenderableWidget(Button.builder(Component.literal("Закрыть"), b -> onClose())
                .bounds(left + PANEL_W - 116, top + PANEL_H - 54, 94, 24).build());
    }

    private void applyAndRefresh() {
        VibeOptConfig.apply(Minecraft.getInstance());
        VibeOptConfig.save();
        rebuildWidgets();
    }

    private static Component toggle(String name, boolean enabled) {
        return Component.literal(name + "  •  " + (enabled ? "§aВКЛ" : "§cВЫКЛ"));
    }

    private static void openLink(String url) {
        try {
            if (Desktop.isDesktopSupported()) Desktop.getDesktop().browse(URI.create(url));
        } catch (Exception ignored) {
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;
        graphics.fill(left, top, left + PANEL_W, top + PANEL_H, 0xF0191B2A);
        graphics.fill(left, top, left + PANEL_W, top + 3, 0xFF9B5CFF);
        graphics.drawString(font, "VibeOpt", left + 22, top + 20, 0xFFFFFFFF, true);
        graphics.drawString(font, "OPTIMIZATION CENTER", left + 22, top + 43, 0xFFB7A5D9, false);
        graphics.drawString(font, "FABRIC 1.21.11  |  RIGHT SHIFT", left + 248, top + 25, 0xFF9295A8, false);
        graphics.drawString(font, "Авторы: vibecoder_  •  smerk3r  •  ItzRealJudeloww",
                left + 22, top + PANEL_H - 19, 0xFF9295A8, false);
        graphics.drawString(font, "* Экспериментальная настройка интерфейса; LOD пока не реализован.",
                left + 22, top + 245, 0xFFDBB978, false);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public void onClose() {
        VibeOptConfig.save();
        Minecraft.getInstance().setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
