package com.bongo.client;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.MinecraftClient;

public class InputHandler {

    public static KeyBinding openEditorKey;
    public static boolean leftPawPressed = false;
    public static boolean rightPawPressed = false;

    public static void init() {
        openEditorKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.bongocathud.open_editor",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_O,
                "category.bongocathud.general"));
    }

    public static void tick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null)
            return;

        long window = client.getWindow().getHandle();

        leftPawPressed = false;
        for (int k = GLFW.GLFW_KEY_SPACE; k <= GLFW.GLFW_KEY_LAST; k++) {
            if (InputUtil.isKeyPressed(window, k)) {
                leftPawPressed = true;
                break;
            }
        }

        rightPawPressed = false;
        for (int m = GLFW.GLFW_MOUSE_BUTTON_1; m <= GLFW.GLFW_MOUSE_BUTTON_5; m++) {
            if (GLFW.glfwGetMouseButton(window, m) == GLFW.GLFW_PRESS) {
                rightPawPressed = true;
                break;
            }
        }
    }
}
