// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import com.bongo.facade.Txt;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;

public class ModMenuIntegration implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            //? if yarn {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen((net.minecraft.client.gui.screen.Screen) parent)
                    .setTitle((net.minecraft.text.Text) Txt.literal("Bongo Cat Settings"))
                    .setSavingRunnable(ModConfig::save);
            //?} else {
            /*ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen((net.minecraft.client.gui.screens.Screen) parent)
                    .setTitle((net.minecraft.network.chat.Component) Txt.literal("Bongo Cat Settings"))
                    .setSavingRunnable(ModConfig::save);*/
            //?}

            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(
                    //? if yarn {
                    (net.minecraft.text.Text) Txt.literal("General")
                    //?} else {
                    /*(net.minecraft.network.chat.Component) Txt.literal("General")*/
                    //?}
            );

            general.addEntry(entryBuilder.startIntSlider(
                            //? if yarn {
                            (net.minecraft.text.Text) Txt.literal("Strike Speed (ms)")
                            //?} else {
                            /*(net.minecraft.network.chat.Component) Txt.literal("Strike Speed (ms)")*/
                            //?}
                            , ModConfig.strikeSpeedMs, 10, 200)
                    .setDefaultValue(50)
                    .setSaveConsumer(value -> ModConfig.strikeSpeedMs = value)
                    .build());

            general.addEntry(entryBuilder.startFloatField(
                            //? if yarn {
                            (net.minecraft.text.Text) Txt.literal("HUD Scale")
                            //?} else {
                            /*(net.minecraft.network.chat.Component) Txt.literal("HUD Scale")*/
                            //?}
                            , ModConfig.hudScale)
                    .setDefaultValue(1.0f)
                    .setMin(0.2f)
                    .setMax(4.0f)
                    .setSaveConsumer(value -> ModConfig.hudScale = value)
                    .build());

            return builder.build();
        };
    }
}
