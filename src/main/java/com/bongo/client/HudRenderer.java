package com.bongo.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import com.bongo.config.ModConfig;

public class HudRenderer implements HudRenderCallback {

    private static final Identifier CAT_BASE = Identifier.of("bongocathud", "textures/hud/cat_base.png");
    private static final Identifier CAT_DESK = Identifier.of("bongocathud", "textures/hud/cat_desk.png");
    private static final Identifier MOUSE = Identifier.of("bongocathud", "textures/hud/mouse.png");
    private static final Identifier PAW_LEFT_UP = Identifier.of("bongocathud", "textures/hud/paw_left_up.png");
    private static final Identifier PAW_LEFT_DOWN = Identifier.of("bongocathud", "textures/hud/paw_left_down.png");
    private static final Identifier PAW_RIGHT_UP = Identifier.of("bongocathud", "textures/hud/paw_right_up.png");
    private static final Identifier PAW_RIGHT_DOWN = Identifier.of("bongocathud", "textures/hud/paw_right_down.png");

    private long lastLeftStrike = 0;
    private long lastRightStrike = 0;

    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.hudHidden || client.currentScreen instanceof HudEditorScreen)
            return;

        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();
        int catWidth = (int) (256 * ModConfig.hudScale);
        int catHeight = (int) (256 * ModConfig.hudScale);

        boolean needsResave = false;
        if (ModConfig.hudX > 1.0f) {
            ModConfig.hudX = Math.min(1.0f, ModConfig.hudX / screenWidth);
            needsResave = true;
        }
        if (ModConfig.hudY > 1.0f) {
            ModConfig.hudY = Math.min(1.0f, ModConfig.hudY / screenHeight);
            needsResave = true;
        }
        if (needsResave) ModConfig.save();

        int absX = (int) (ModConfig.hudX * (screenWidth - catWidth));
        int absY = (int) (ModConfig.hudY * (screenHeight - catHeight));

        renderCat(drawContext, absX, absY, ModConfig.hudScale);
    }

    public void renderCat(DrawContext drawContext, int x, int y, float scale) {
        drawContext.getMatrices().push();
        drawContext.getMatrices().translate(x, y, 0);
        drawContext.getMatrices().scale(scale, scale, 1.0f);

        long currentTime = System.currentTimeMillis();

        boolean showLeftDown = InputHandler.leftPawPressed;
        if (showLeftDown)
            lastLeftStrike = currentTime;
        else if (currentTime - lastLeftStrike < ModConfig.strikeSpeedMs)
            showLeftDown = true;

        boolean showRightDown = InputHandler.rightPawPressed;
        if (showRightDown)
            lastRightStrike = currentTime;
        else if (currentTime - lastRightStrike < ModConfig.strikeSpeedMs)
            showRightDown = true;

        drawContext.drawTexture(CAT_BASE, 0, 0, 0, 0, 256, 256, 256, 256);

        drawContext.drawTexture(CAT_DESK, 0, 0, 0, 0, 256, 256, 256, 256);

        int mouseX = 15;
        int mouseY = 130;
        int mouseSize = 64;

        if (showRightDown) {
            drawContext.setShaderColor(1.0f, 0.7f, 0.7f, 1.0f);
            drawContext.drawTexture(MOUSE, mouseX, mouseY + 2, 0, 0, mouseSize, mouseSize, mouseSize, mouseSize); 
            drawContext.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        } else {
            drawContext.drawTexture(MOUSE, mouseX, mouseY, 0, 0, mouseSize, mouseSize, mouseSize, mouseSize);
        }

        if (showLeftDown)
            drawContext.drawTexture(PAW_LEFT_DOWN, 0, 0, 0, 0, 256, 256, 256, 256);
        else
            drawContext.drawTexture(PAW_LEFT_UP, 0, 0, 0, 0, 256, 256, 256, 256);

        if (showRightDown)
            drawContext.drawTexture(PAW_RIGHT_DOWN, 0, 0, 0, 0, 256, 256, 256, 256);
        else
            drawContext.drawTexture(PAW_RIGHT_UP, 0, 0, 0, 0, 256, 256, 256, 256);

        drawContext.getMatrices().pop();
    }
}
