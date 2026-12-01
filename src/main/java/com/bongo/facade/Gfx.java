// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.facade;

/**
 * Drawing facade. The render context is {@link net.minecraft.client.gui.DrawContext} on yarn and
 * {@link net.minecraft.client.gui.GuiGraphicsExtractor} on Mojmap (26.x); both are taken as {@code Object}
 * and cast inside. Colours are plain RGBA ints so no mapping-specific colour classes leak.
 */
public final class Gfx {

    private Gfx() {
    }

    public static void drawTex(Object graphics, Object texture, int x, int y, int width, int height) {
        //? if yarn {
        //? if <1.21.2 {
        ((net.minecraft.client.gui.DrawContext) graphics).drawTexture(
                (net.minecraft.util.Identifier) texture, x, y, 0, 0, width, height, width, height);
        //?} elif <1.21.6 {
        /*((net.minecraft.client.gui.DrawContext) graphics).drawTexture(
                (java.util.function.Function<net.minecraft.util.Identifier, net.minecraft.client.render.RenderLayer>)
                net.minecraft.client.render.RenderLayer::getGuiTextured,
                (net.minecraft.util.Identifier) texture, x, y, 0f, 0f, width, height, width, height);*/
        //?} else {
        /*((net.minecraft.client.gui.DrawContext) graphics).drawTexture(
                net.minecraft.client.gl.RenderPipelines.GUI_TEXTURED,
                (net.minecraft.util.Identifier) texture, x, y, 0f, 0f, width, height, width, height);*/
        //?}
        //?} else {
        /*((net.minecraft.client.gui.GuiGraphicsExtractor) graphics).blit(
                net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED,
                (net.minecraft.resources.Identifier) texture, x, y, 0f, 0f, width, height, width, height);*/
        //?}
    }

    public static void fill(Object graphics, int x1, int y1, int x2, int y2, int color) {
        //? if yarn {
        ((net.minecraft.client.gui.DrawContext) graphics).fill(x1, y1, x2, y2, color);
        //?} else {
        /*((net.minecraft.client.gui.GuiGraphicsExtractor) graphics).fill(x1, y1, x2, y2, color);*/
        //?}
    }

    public static void centeredText(Object graphics, Object font, Object text, int centerX, int y, int color) {
        //? if yarn {
        ((net.minecraft.client.gui.DrawContext) graphics)
                .drawCenteredTextWithShadow((net.minecraft.client.font.TextRenderer) font,
                        (net.minecraft.text.Text) text, centerX, y, color);
        //?} else {
        /*((net.minecraft.client.gui.GuiGraphicsExtractor) graphics)
                .centeredText((net.minecraft.client.gui.Font) font,
                        (net.minecraft.network.chat.Component) text, centerX, y, color);*/
        //?}
    }
}
