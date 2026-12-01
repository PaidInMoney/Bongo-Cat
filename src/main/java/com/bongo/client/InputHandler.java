// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.client;

import com.bongo.facade.Keys;
import com.bongo.facade.Mc;

/**
 * Input handling. Absorbs the keybind API split (String category before 1.21.9,
 * {@code KeyBinding.Category} on 1.21.9-1.21.11, {@code KeyMapping}/{@code KeyMappingHelper} on 26.x)
 * and the GLFW -> SDL input split at 26.3, so {@link #init} no longer crashes on 1.21.11 (issue #1).
 */
public class InputHandler {

    public static Object openEditorKey;
    public static boolean leftPawPressed = false;
    public static boolean rightPawPressed = false;

    public static void init() {
        //? if yarn {
        //? if >=1.21.9 {
        /*Object category = net.minecraft.client.option.KeyBinding.Category.create(
                (net.minecraft.util.Identifier) Mc.id("bongocathud", "general"));
        openEditorKey = net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(
                new net.minecraft.client.option.KeyBinding("key.bongocathud.open_editor", Keys.KEY_K,
                        (net.minecraft.client.option.KeyBinding.Category) category));
        *///?} else {
        openEditorKey = net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(
                new net.minecraft.client.option.KeyBinding("key.bongocathud.open_editor",
                        net.minecraft.client.util.InputUtil.Type.KEYSYM, Keys.KEY_K,
                        "category.bongocathud.general"));
        //?}
        //?} else if >=26.3 {
        /*Object category = net.minecraft.client.KeyMapping.Category.register(
                (net.minecraft.resources.Identifier) Mc.id("bongocathud", "general"));
        openEditorKey = net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(
                new net.minecraft.client.KeyMapping("key.bongocathud.open_editor",
                        com.mojang.blaze3d.platform.InputConstants.Type.KEYBOARD,
                        Keys.KEY_K, (net.minecraft.client.KeyMapping.Category) category));*/
        //?} else {
        /*Object category = net.minecraft.client.KeyMapping.Category.register(
                (net.minecraft.resources.Identifier) Mc.id("bongocathud", "general"));
        openEditorKey = net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(
                new net.minecraft.client.KeyMapping("key.bongocathud.open_editor",
                        com.mojang.blaze3d.platform.InputConstants.Type.KEYSYM,
                        Keys.KEY_K, (net.minecraft.client.KeyMapping.Category) category));*/
        //?}
    }

    public static void tick() {
        Object client = Mc.client();
        if (!Mc.hasPlayer(client)) {
            leftPawPressed = false;
            rightPawPressed = false;
            return;
        }
        leftPawPressed = Keys.anyKeyPressed(client);
        rightPawPressed = Keys.anyMouseButtonPressed(client);
    }

    /** Consumes one queued press; {@code true} once per key-down (used for the editor hotkey). */
    public static boolean wasPressed(Object binding) {
        //? if yarn {
        return ((net.minecraft.client.option.KeyBinding) binding).wasPressed();
        //?} else {
        /*return ((net.minecraft.client.KeyMapping) binding).consumeClick();*/
        //?}
    }
}
