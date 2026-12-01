// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.client;

import com.bongo.config.ModConfig;
import com.bongo.facade.Gfx;
import com.bongo.facade.Mc;
import com.bongo.facade.ScreenBase;
import com.bongo.facade.Txt;

public class HudEditorScreen extends ScreenBase {

    private final Object parent;
    private final HudRenderer renderer = new HudRenderer();
    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public HudEditorScreen(Object parent) {
        super(Txt.literal("Bongo Cat HUD Editor"));
        this.parent = parent;
    }

    /** {@code [absX, absY, width, height]} of the cat in scaled screen space. */
    private int[] catRect() {
        Object client = Mc.client();
        int screenWidth = Mc.scaledWidth(client);
        int screenHeight = Mc.scaledHeight(client);
        if (ModConfig.normalize(screenWidth, screenHeight)) {
            ModConfig.save();
        }
        int catWidth = HudRenderer.displayWidth(ModConfig.hudScale);
        int catHeight = HudRenderer.displayHeight(ModConfig.hudScale);
        int absX = 0;
        int absY = 0;
        if (screenWidth > catWidth && screenHeight > catHeight) {
            absX = (int) (ModConfig.hudX * (screenWidth - catWidth));
            absY = (int) (ModConfig.hudY * (screenHeight - catHeight));
        }
        return new int[] { absX, absY, catWidth, catHeight };
    }

    @Override
    protected void renderScreen(Object graphics, int mouseX, int mouseY, float delta) {
        Object client = Mc.client();
        int screenWidth = Mc.scaledWidth(client);
        int screenHeight = Mc.scaledHeight(client);
        Gfx.fill(graphics, 0, 0, screenWidth, screenHeight, 0x55000000);
        Gfx.centeredText(graphics, font(), Txt.literal("Drag to move Bongo Cat. Scroll to scale."),
                screenWidth / 2, 20, 0xFFFFFF);

        int[] rect = catRect();
        if (rect[2] > 0 && rect[3] > 0) {
            renderer.renderCat(graphics, rect[0], rect[1], ModConfig.hudScale);
        }
    }

    @Override
    protected boolean click(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        int[] rect = catRect();
        if (mouseX >= rect[0] && mouseX <= rect[0] + rect[2]
                && mouseY >= rect[1] && mouseY <= rect[1] + rect[3]) {
            dragging = true;
            dragOffsetX = (int) mouseX - rect[0];
            dragOffsetY = (int) mouseY - rect[1];
            return true;
        }
        return false;
    }

    @Override
    protected boolean drag(double mouseX, double mouseY) {
        if (!dragging) {
            return false;
        }
        Object client = Mc.client();
        int screenWidth = Mc.scaledWidth(client);
        int screenHeight = Mc.scaledHeight(client);
        int catWidth = HudRenderer.displayWidth(ModConfig.hudScale);
        int catHeight = HudRenderer.displayHeight(ModConfig.hudScale);

        int newAbsX = (int) mouseX - dragOffsetX;
        int newAbsY = (int) mouseY - dragOffsetY;
        newAbsX = Math.clamp(newAbsX, 0, Math.max(0, screenWidth - catWidth));
        newAbsY = Math.clamp(newAbsY, 0, Math.max(0, screenHeight - catHeight));

        ModConfig.hudX = (float) newAbsX / Math.max(1, screenWidth - catWidth);
        ModConfig.hudY = (float) newAbsY / Math.max(1, screenHeight - catHeight);
        return true;
    }

    @Override
    protected boolean release() {
        if (!dragging) {
            return false;
        }
        dragging = false;
        ModConfig.save();
        return true;
    }

    @Override
    protected void scroll(double verticalAmount) {
        ModConfig.hudScale += (float) (verticalAmount * 0.1f);
        ModConfig.clamp();
        ModConfig.save();
    }

    @Override
    protected void closeScreen() {
        ModConfig.save();
        Mc.setScreen(Mc.client(), parent);
    }
}
