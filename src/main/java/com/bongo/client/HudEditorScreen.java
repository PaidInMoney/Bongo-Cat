package com.bongo.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import com.bongo.config.ModConfig;

public class HudEditorScreen extends Screen {

    private final Screen parent;
    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;
    private final HudRenderer renderer = new HudRenderer();

    public HudEditorScreen(Screen parent) {
        super(Text.literal("Bongo Cat HUD Editor"));
        this.parent = parent;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        MinecraftClient client = MinecraftClient.getInstance();
        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();
        
        context.fill(0, 0, screenWidth, screenHeight, 0x55000000);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Drag to move Bongo Cat. Scroll to scale."),
                screenWidth / 2, 20, 0xFFFFFF);

        int catWidth = (int) (256 * ModConfig.hudScale);
        int catHeight = (int) (256 * ModConfig.hudScale);
        int absX = (int) (ModConfig.hudX * (screenWidth - catWidth));
        int absY = (int) (ModConfig.hudY * (screenHeight - catHeight));
        
        renderer.renderCat(context, absX, absY, ModConfig.hudScale);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            MinecraftClient client = MinecraftClient.getInstance();
            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();
            int catWidth = (int) (256 * ModConfig.hudScale);
            int catHeight = (int) (256 * ModConfig.hudScale);
            
            int absX = (int) (ModConfig.hudX * (screenWidth - catWidth));
            int absY = (int) (ModConfig.hudY * (screenHeight - catHeight));

            if (mouseX >= absX && mouseX <= absX + catWidth &&
                    mouseY >= absY && mouseY <= absY + catHeight) {
                dragging = true;
                dragOffsetX = (int) mouseX - absX;
                dragOffsetY = (int) mouseY - absY;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            MinecraftClient client = MinecraftClient.getInstance();
            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();
            int catWidth = (int) (256 * ModConfig.hudScale);
            int catHeight = (int) (256 * ModConfig.hudScale);

            int newAbsX = (int) mouseX - dragOffsetX;
            int newAbsY = (int) mouseY - dragOffsetY;

            if (newAbsX < 0) newAbsX = 0;
            if (newAbsY < 0) newAbsY = 0;
            if (newAbsX > screenWidth - catWidth) newAbsX = screenWidth - catWidth;
            if (newAbsY > screenHeight - catHeight) newAbsY = screenHeight - catHeight;

            ModConfig.hudX = (float) newAbsX / Math.max(1, screenWidth - catWidth);
            ModConfig.hudY = (float) newAbsY / Math.max(1, screenHeight - catHeight);

            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            dragging = false;
            ModConfig.save();
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        ModConfig.hudScale += (float) (verticalAmount * 0.1f);
        if (ModConfig.hudScale < 0.2f)
            ModConfig.hudScale = 0.2f;
        if (ModConfig.hudScale > 4.0f)
            ModConfig.hudScale = 4.0f;
        ModConfig.save();
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public void close() {
        if (this.client != null) {
            this.client.setScreen(this.parent);
        }
    }
}
