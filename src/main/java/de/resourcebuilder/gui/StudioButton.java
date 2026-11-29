package de.resourcebuilder.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

class StudioButton extends Button {
    private final Boolean selectedTab;
    private final StudioTab tabIcon;

    StudioButton(int x, int y, int w, int h, String label, Runnable action) {
        this(x, y, w, h, label, null, null, action);
    }

    StudioButton(int x, int y, int w, int h, String label, Boolean selectedTab, Runnable action) {
        this(x, y, w, h, label, selectedTab, null, action);
    }

    StudioButton(
            int x,
            int y,
            int w,
            int h,
            String label,
            Boolean selectedTab,
            StudioTab tabIcon,
            Runnable action) {
        super(x, y, w, h, Component.literal(label), b -> action.run(), DEFAULT_NARRATION);
        this.selectedTab = selectedTab;
        this.tabIcon = tabIcon;
    }

    @Override
    public void playDownSound(net.minecraft.client.sounds.SoundManager sounds) {
        if (de.resourcebuilder.StudioSettings.S.clickSounds) super.playDownSound(sounds);
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor g, int mx, int my, float dt) {
        int x = getX(), y = getY(), w = getWidth(), h = getHeight();
        boolean selected = Boolean.TRUE.equals(selectedTab);
        if (isHoveredOrFocused() || selected || selectedTab == null) {
            int color = isHoveredOrFocused() ? 0x99516364 : selected ? 0x773e5854 : 0x663d5056;
            StudioScreen.rounded(g, x, y, x + w, y + h, 5, color);
        }
        var font = Minecraft.getInstance().font;
        int iconWidth = tabIcon == null ? 0 : 14;
        String label =
                font.plainSubstrByWidth(getMessage().getString(), Math.max(1, w - iconWidth - 4));
        int start = x + (w - font.width(label) - iconWidth) / 2;
        if (tabIcon != null)
            drawIcon(
                    g,
                    tabIcon.icon,
                    start,
                    y + (h - 10) / 2,
                    selected ? TextureStudioScreen.ACCENT : TextureStudioScreen.MUTED);
        g.text(
                font,
                label,
                start + iconWidth,
                y + (h - 8) / 2,
                selected ? TextureStudioScreen.ACCENT : active ? 0xffdfebe6 : 0xff829089,
                false);
    }

    private static void drawIcon(
            GuiGraphicsExtractor g, StudioTab.Icon icon, int x, int y, int color) {
        switch (icon) {
            case ITEM -> {
                g.outline(x + 2, y + 2, 7, 7, color);
                g.fill(x + 4, y, x + 7, y + 2, color);
            }
            case ARMOR -> {
                g.fill(x + 1, y + 1, x + 4, y + 4, color);
                g.fill(x + 8, y + 1, x + 11, y + 4, color);
                g.outline(x + 3, y + 2, 6, 8, color);
            }
            case BLOCK -> {
                g.outline(x + 1, y + 1, 10, 9, color);
                g.fill(x + 2, y + 2, x + 10, y + 4, color);
            }
            case HOTBAR -> {
                g.outline(x, y + 2, 11, 6, color);
                for (int i = 1; i <= 2; i++)
                    g.fill(x + 1 + i * 3, y + 3, x + 2 + i * 3, y + 7, color);
            }
            case HEART -> {
                g.fill(x + 1, y + 2, x + 5, y + 6, color);
                g.fill(x + 6, y + 2, x + 10, y + 6, color);
                g.fill(x + 3, y + 5, x + 8, y + 8, color);
                g.fill(x + 5, y + 8, x + 6, y + 10, color);
            }
            case SKY -> {
                g.fill(x + 4, y, x + 8, y + 2, color);
                g.fill(x + 2, y + 2, x + 5, y + 8, color);
                g.fill(x + 4, y + 8, x + 9, y + 10, color);
                g.fill(x + 7, y + 6, x + 10, y + 8, color);
            }
            case FONT -> {
                g.fill(x + 4, y, x + 7, y + 10, color);
                g.fill(x + 2, y + 2, x + 9, y + 4, color);
                g.fill(x + 1, y + 8, x + 4, y + 10, color);
                g.fill(x + 7, y + 8, x + 10, y + 10, color);
            }
            case CROSSHAIR -> {
                g.fill(x + 5, y, x + 6, y + 4, color);
                g.fill(x + 5, y + 7, x + 6, y + 11, color);
                g.fill(x, y + 5, x + 4, y + 6, color);
                g.fill(x + 7, y + 5, x + 11, y + 6, color);
            }
            case SPARK -> {
                g.fill(x + 5, y, x + 6, y + 11, color);
                g.fill(x, y + 5, x + 11, y + 6, color);
                g.fill(x + 2, y + 2, x + 4, y + 4, color);
                g.fill(x + 7, y + 7, x + 9, y + 9, color);
            }
            case LIGHTNING -> {
                g.fill(x + 5, y, x + 10, y + 2, color);
                g.fill(x + 3, y + 2, x + 8, y + 6, color);
                g.fill(x + 1, y + 5, x + 6, y + 7, color);
                g.fill(x + 3, y + 7, x + 5, y + 11, color);
            }
            case SOUND -> {
                g.fill(x + 1, y + 4, x + 4, y + 8, color);
                g.fill(x + 4, y + 2, x + 7, y + 10, color);
                g.fill(x + 8, y + 3, x + 9, y + 9, color);
                g.fill(x + 10, y + 5, x + 11, y + 7, color);
            }
        }
    }
}
