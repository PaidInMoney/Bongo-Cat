package com.bongo.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;

public class ModMenuIntegration implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Text.literal("Bongo Cat Settings"))
                    .setSavingRunnable(ModConfig::save);

            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(Text.literal("General"));



            general.addEntry(
                    entryBuilder.startIntSlider(Text.literal("Strike Speed (ms)"), ModConfig.strikeSpeedMs, 10, 200)
                            .setDefaultValue(50)
                            .setSaveConsumer(newValue -> ModConfig.strikeSpeedMs = newValue)
                            .build());

            general.addEntry(entryBuilder.startFloatField(Text.literal("HUD Scale"), ModConfig.hudScale)
                    .setDefaultValue(1.0f)
                    .setMin(0.2f)
                    .setMax(4.0f)
                    .setSaveConsumer(newValue -> ModConfig.hudScale = newValue)
                    .build());

            return builder.build();
        };
    }
}
