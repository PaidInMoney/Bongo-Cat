// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.facade;

/**
 * Client / HUD facade. Everything the mod touches on the running client goes through here as
 * {@code Object}, so only this file names {@code MinecraftClient} vs {@code Minecraft}, the two
 * {@code Identifier} packages, {@code hudHidden} vs {@code hideGui} vs {@code Hud#isHidden}, and the
 * {@code HudRenderCallback} vs {@code HudElementRegistry} registration split.
 */
public final class Mc {

    private Mc() {
    }

    public static Object client() {
        //? if yarn {
        return net.minecraft.client.MinecraftClient.getInstance();
        //?} else {
        /*return net.minecraft.client.Minecraft.getInstance();*/
        //?}
    }

    public static int scaledWidth(Object client) {
        //? if yarn {
        return ((net.minecraft.client.MinecraftClient) client).getWindow().getScaledWidth();
        //?} else {
        /*return ((net.minecraft.client.Minecraft) client).getWindow().getGuiScaledWidth();*/
        //?}
    }

    public static int scaledHeight(Object client) {
        //? if yarn {
        return ((net.minecraft.client.MinecraftClient) client).getWindow().getScaledHeight();
        //?} else {
        /*return ((net.minecraft.client.Minecraft) client).getWindow().getGuiScaledHeight();*/
        //?}
    }

    public static void setScreen(Object client, Object screen) {
        //? if yarn {
        ((net.minecraft.client.MinecraftClient) client)
                .setScreen((net.minecraft.client.gui.screen.Screen) screen);
        //?} else if <26.2 {
        /*((net.minecraft.client.Minecraft) client).setScreen((net.minecraft.client.gui.screens.Screen) screen);*/
        //?} else {
        /*((net.minecraft.client.Minecraft) client).gui.setScreen((net.minecraft.client.gui.screens.Screen) screen);*/
        //?}
    }

    public static Object currentScreen(Object client) {
        //? if yarn {
        return ((net.minecraft.client.MinecraftClient) client).currentScreen;
        //?} else if <26.2 {
        /*return ((net.minecraft.client.Minecraft) client).screen;*/
        //?} else {
        /*return ((net.minecraft.client.Minecraft) client).gui.screen();*/
        //?}
    }

    public static boolean hasPlayer(Object client) {
        //? if yarn {
        return ((net.minecraft.client.MinecraftClient) client).player != null;
        //?} else {
        /*return ((net.minecraft.client.Minecraft) client).player != null;*/
        //?}
    }

    public static boolean guiHidden(Object client) {
        //? if yarn {
        return ((net.minecraft.client.MinecraftClient) client).options.hudHidden;
        //?} else if <26.2 {
        /*return ((net.minecraft.client.Minecraft) client).options.hideGui;*/
        //?} else {
        /*return ((net.minecraft.client.Minecraft) client).gui.hud.isHidden();*/
        //?}
    }

    public static Object id(String namespace, String path) {
        //? if yarn {
        return net.minecraft.util.Identifier.of(namespace, path);
        //?} else {
        /*return net.minecraft.resources.Identifier.fromNamespaceAndPath(namespace, path);*/
        //?}
    }

    public static void registerHud(Object renderer) {
        //? if yarn {
        net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback.EVENT.register(
                (ctx, tick) -> ((com.bongo.client.HudRenderer) renderer).render(ctx, tick));
        //?} else {
        /*net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry.addLast(
                (net.minecraft.resources.Identifier) id("bongocathud", "overlay"),
                (graphics, tracker) -> ((com.bongo.client.HudRenderer) renderer).render(graphics, tracker));*/
        //?}
    }
}
