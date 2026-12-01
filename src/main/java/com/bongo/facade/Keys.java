// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.facade;

/**
 * Input facade. GLFW (and GLFW key codes) through 26.2; vanilla SDL scancodes on 26.3+. The key and
 * mouse predicates absorb the window-handle vs {@code Window} and keycode vs scancode splits.
 */
public final class Keys {

    private Keys() {
    }

    public static final int KEY_K;
    public static final int SCAN_LIMIT;

    static {
        //? if yarn {
        KEY_K = org.lwjgl.glfw.GLFW.GLFW_KEY_K;
        SCAN_LIMIT = org.lwjgl.glfw.GLFW.GLFW_KEY_LAST;
        //?} else if >=26.3 {
        /*KEY_K = org.lwjgl.sdl.SDLScancode.SDL_SCANCODE_K;*/
        /*SCAN_LIMIT = org.lwjgl.sdl.SDLScancode.SDL_SCANCODE_COUNT;*/
        //?} else {
        /*KEY_K = com.mojang.blaze3d.platform.InputConstants.KEY_K;*/
        /*SCAN_LIMIT = org.lwjgl.glfw.GLFW.GLFW_KEY_LAST;*/
        //?}
    }

    /** {@code true} while any keyboard key is held. */
    public static boolean anyKeyPressed(Object client) {
        //? if yarn {
        net.minecraft.client.MinecraftClient mc = (net.minecraft.client.MinecraftClient) client;
        long handle = mc.getWindow().getHandle();
        for (int k = org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE; k <= SCAN_LIMIT; k++) {
            if (org.lwjgl.glfw.GLFW.glfwGetKey(handle, k) == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
                return true;
            }
        }
        return false;
        //?} else if >=26.3 {
        /*for (int k = 0; k < SCAN_LIMIT; k++) {
            if (com.mojang.blaze3d.platform.InputConstants.isKeyDown(k)) {
                return true;
            }
        }
        return false;*/
        //?} else {
        /*com.mojang.blaze3d.platform.Window window = ((net.minecraft.client.Minecraft) client).getWindow();
        for (int k = org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE; k <= SCAN_LIMIT; k++) {
            if (com.mojang.blaze3d.platform.InputConstants.isKeyDown(window, k)) {
                return true;
            }
        }
        return false;*/
        //?}
    }

    /** {@code true} while any mouse button is held. */
    public static boolean anyMouseButtonPressed(Object client) {
        //? if yarn {
        long handle = ((net.minecraft.client.MinecraftClient) client).getWindow().getHandle();
        return glfwAnyMouseButton(handle);
        //?} else if >=26.3 {
        /*int state = org.lwjgl.sdl.SDLMouse.SDL_GetMouseState(null, null);
        return (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_LMASK) != 0
                || (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_RMASK) != 0
                || (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_MMASK) != 0
                || (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_X1MASK) != 0
                || (state & org.lwjgl.sdl.SDLMouse.SDL_BUTTON_X2MASK) != 0;*/
        //?} else {
        /*long handle = ((net.minecraft.client.Minecraft) client).getWindow().handle();
        return glfwAnyMouseButton(handle);*/
        //?}
    }

    //? if yarn || <26.3 {
    private static boolean glfwAnyMouseButton(long handle) {
        for (int b = org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_1; b <= org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_5; b++) {
            if (org.lwjgl.glfw.GLFW.glfwGetMouseButton(handle, b) == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
                return true;
            }
        }
        return false;
    }
    //?}
}
