// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.facade;

/**
 * Text factory facade. Callers pass text around as {@code Object} and never name {@code Text} (yarn)
 * vs {@code Component} (Mojmap); only this file (and the drawing/widget facades that consume the
 * value) carries the split.
 */
public final class Txt {

    private Txt() {
    }

    public static Object literal(String s) {
        //? if yarn {
        return net.minecraft.text.Text.literal(s);
        //?} else {
        /*return net.minecraft.network.chat.Component.literal(s);*/
        //?}
    }

    public static String str(Object text) {
        //? if yarn {
        return ((net.minecraft.text.Text) text).getString();
        //?} else {
        /*return ((net.minecraft.network.chat.Component) text).getString();*/
        //?}
    }
}
