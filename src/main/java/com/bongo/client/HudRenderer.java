// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.client;

import com.bongo.config.ModConfig;
import com.bongo.facade.Gfx;
import com.bongo.facade.Mc;

/**
 * Draws the cat, mouse and paws. The art is a 612x354 canvas; it is shown at its native aspect ratio
 * scaled down to the 256px footprint the mod always used, so old configs keep their size and the
 * mouse can sit at its real spot on the mousepad (150,195) instead of being squashed to 256x256.
 */
public class HudRenderer {

    private static final int TEX_W = 612;
    private static final int TEX_H = 354;
    private static final int DISPLAY_W = 256;
    private static final float ART = DISPLAY_W / (float) TEX_W;
    private static final int DISPLAY_H = Math.round(TEX_H * ART);

    private static final int MOUSE_X = 150;
    private static final int MOUSE_Y = 195;
    private static final int MOUSE_W = 104;
    private static final int MOUSE_H = 68;

    private long lastLeftStrike = 0;
    private long lastRightStrike = 0;

    //? if yarn {
    private final net.minecraft.util.Identifier CAT_DESK =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/cat_desk.png");
    private final net.minecraft.util.Identifier MOUSE =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/mouse.png");
    private final net.minecraft.util.Identifier PAW_LEFT_UP =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/paw_left_up.png");
    private final net.minecraft.util.Identifier PAW_LEFT_DOWN =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/paw_left_down.png");
    private final net.minecraft.util.Identifier PAW_RIGHT_UP =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/paw_right_up.png");
    private final net.minecraft.util.Identifier PAW_RIGHT_DOWN =
            net.minecraft.util.Identifier.of("bongocathud", "textures/hud/paw_right_down.png");
    //?} else {
    /*private final net.minecraft.resources.Identifier CAT_DESK =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/cat_desk.png");
    private final net.minecraft.resources.Identifier MOUSE =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/mouse.png");
    private final net.minecraft.resources.Identifier PAW_LEFT_UP =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/paw_left_up.png");
    private final net.minecraft.resources.Identifier PAW_LEFT_DOWN =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/paw_left_down.png");
    private final net.minecraft.resources.Identifier PAW_RIGHT_UP =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/paw_right_up.png");
    private final net.minecraft.resources.Identifier PAW_RIGHT_DOWN =
            net.minecraft.resources.Identifier.fromNamespaceAndPath("bongocathud", "textures/hud/paw_right_down.png");*/
    //?}

    public static int displayWidth(float scale) {
        return Math.round(DISPLAY_W * scale);
    }

    public static int displayHeight(float scale) {
        return Math.round(DISPLAY_H * scale);
    }

    //? if yarn {
    public void render(net.minecraft.client.gui.DrawContext context, net.minecraft.client.render.RenderTickCounter tick) {
        render((Object) context);
    }
    //?} else {
    /*public void render(net.minecraft.client.gui.GuiGraphicsExtractor graphics, net.minecraft.client.DeltaTracker delta) {
        render((Object) graphics);
    }*/
    //?}

    private void render(Object graphics) {
        Object client = Mc.client();
        if (Mc.guiHidden(client) || Mc.currentScreen(client) instanceof HudEditorScreen) {
            return;
        }

        int screenWidth = Mc.scaledWidth(client);
        int screenHeight = Mc.scaledHeight(client);
        if (ModConfig.normalize(screenWidth, screenHeight)) {
            ModConfig.save();
        }
        int catWidth = displayWidth(ModConfig.hudScale);
        int catHeight = displayHeight(ModConfig.hudScale);
        if (screenWidth <= catWidth || screenHeight <= catHeight) {
            return;
        }

        int absX = (int) (ModConfig.hudX * (screenWidth - catWidth));
        int absY = (int) (ModConfig.hudY * (screenHeight - catHeight));
        renderCat(graphics, absX, absY, ModConfig.hudScale);
    }

    public void renderCat(Object graphics, int x, int y, float scale) {
        long now = System.currentTimeMillis();

        boolean showLeftDown = InputHandler.leftPawPressed;
        if (showLeftDown) {
            lastLeftStrike = now;
        } else if (now - lastLeftStrike < ModConfig.strikeSpeedMs) {
            showLeftDown = true;
        }

        boolean showRightDown = InputHandler.rightPawPressed;
        if (showRightDown) {
            lastRightStrike = now;
        } else if (now - lastRightStrike < ModConfig.strikeSpeedMs) {
            showRightDown = true;
        }

        float art = ART * scale;
        int catWidth = displayWidth(scale);
        int catHeight = displayHeight(scale);

        Gfx.drawTex(graphics, CAT_DESK, x, y, catWidth, catHeight);

        int mouseX = x + Math.round(MOUSE_X * art);
        int mouseY = y + Math.round((MOUSE_Y + (showRightDown ? 2 : 0)) * art);
        Gfx.drawTex(graphics, MOUSE, mouseX, mouseY,
                Math.round(MOUSE_W * art), Math.round(MOUSE_H * art));

        Gfx.drawTex(graphics, showLeftDown ? PAW_LEFT_DOWN : PAW_LEFT_UP, x, y, catWidth, catHeight);
        Gfx.drawTex(graphics, showRightDown ? PAW_RIGHT_DOWN : PAW_RIGHT_UP, x, y, catWidth, catHeight);
    }
}
