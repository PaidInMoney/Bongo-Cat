// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.facade;

/**
 * Version-neutral screen base. Extends the yarn {@code Screen} on 1.21.x and the Mojmap
 * {@code Screen} on 26.x, and normalises the three mouse-event tiers (doubles &lt;1.21.9,
 * {@code Click} 1.21.9-1.21.11, {@code MouseButtonEvent} 26.x) into plain doubles.
 */
public abstract class ScreenBase extends
        //? if yarn {
        net.minecraft.client.gui.screen.Screen
        //?} else {
        /*net.minecraft.client.gui.screens.Screen*/
        //?}
{

    protected ScreenBase(Object title) {
        //? if yarn {
        super((net.minecraft.text.Text) title);
        //?} else {
        /*super((net.minecraft.network.chat.Component) title);*/
        //?}
    }

    protected abstract void renderScreen(Object graphics, int mouseX, int mouseY, float delta);

    protected abstract boolean click(double mouseX, double mouseY, int button);

    protected abstract boolean drag(double mouseX, double mouseY);

    protected abstract boolean release();

    protected abstract void closeScreen();

    protected abstract void scroll(double verticalAmount);

    protected final Object font() {
        //? if yarn {
        return this.textRenderer;
        //?} else {
        /*return this.font;*/
        //?}
    }

    //? if yarn {
    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        renderScreen(context, mouseX, mouseY, delta);
    }
    //?} else {
    /*@Override
    public void extractRenderState(net.minecraft.client.gui.GuiGraphicsExtractor graphics, int mouseX, int mouseY,
            float delta) {
        renderScreen(graphics, mouseX, mouseY, delta);
    }*/
    //?}

    //? if yarn {
    //? if <1.21.9 {
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return click(mouseX, mouseY, button) || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return drag(mouseX, mouseY) || super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return release() || super.mouseReleased(mouseX, mouseY, button);
    }
    //?} else {
    /*@Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        return click(click.x(), click.y(), click.button()) || super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(net.minecraft.client.gui.Click click, double dragX, double dragY) {
        return drag(click.x(), click.y()) || super.mouseDragged(click, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(net.minecraft.client.gui.Click click) {
        return release() || super.mouseReleased(click);
    }*/
    //?}
    //?} else {
    /*@Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event, boolean doubled) {
        return click(event.x(), event.y(), event.button()) || super.mouseClicked(event, doubled);
    }

    @Override
    public boolean mouseDragged(net.minecraft.client.input.MouseButtonEvent event, double dragX, double dragY) {
        return drag(event.x(), event.y()) || super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(net.minecraft.client.input.MouseButtonEvent event) {
        return release() || super.mouseReleased(event);
    }*/
    //?}

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll(verticalAmount);
        return true;
    }

    //? if yarn {
    @Override
    public void close() {
        closeScreen();
    }
    //?} else {
    /*@Override
    public void onClose() {
        closeScreen();
    }*/
    //?}
}
