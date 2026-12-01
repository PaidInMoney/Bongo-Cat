// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.config;

import net.fabricmc.loader.api.FabricLoader;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class ModConfig {

    public static float hudX = 0.0f;
    public static float hudY = 0.0f;
    public static float hudScale = 1.0f;
    public static int strikeSpeedMs = 50;

    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(),
            "bongocathud.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                JsonObject json = GSON.fromJson(reader, JsonObject.class);
                if (json.has("hudX"))
                    hudX = json.get("hudX").getAsFloat();
                if (json.has("hudY"))
                    hudY = json.get("hudY").getAsFloat();
                if (json.has("hudScale"))
                    hudScale = json.get("hudScale").getAsFloat();
                if (json.has("strikeSpeedMs"))
                    strikeSpeedMs = json.get("strikeSpeedMs").getAsInt();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            save();
        }
        clamp();
    }

    public static void save() {
        clamp();
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            JsonObject json = new JsonObject();
            json.addProperty("hudX", hudX);
            json.addProperty("hudY", hudY);
            json.addProperty("hudScale", hudScale);
            json.addProperty("strikeSpeedMs", strikeSpeedMs);
            GSON.toJson(json, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Keep every value sane so the HUD can never render at an invalid scale or negative position. */
    public static void clamp() {
        hudX = Float.isFinite(hudX) ? Math.max(0.0f, hudX) : 0.0f;
        hudY = Float.isFinite(hudY) ? Math.max(0.0f, hudY) : 0.0f;
        hudScale = Float.isFinite(hudScale) ? Math.clamp(hudScale, 0.2f, 4.0f) : 1.0f;
        if (strikeSpeedMs < 10)
            strikeSpeedMs = 10;
        if (strikeSpeedMs > 2000)
            strikeSpeedMs = 2000;
    }

    /**
     * Converts pre-1.0 configs that stored absolute pixels back to fractions of the free screen
     * space. Returns {@code true} when something changed and should be saved.
     */
    public static boolean normalize(int screenWidth, int screenHeight) {
        boolean changed = false;
        if (hudX > 1.0f) {
            hudX = Math.min(1.0f, hudX / Math.max(1, screenWidth));
            changed = true;
        }
        if (hudY > 1.0f) {
            hudY = Math.min(1.0f, hudY / Math.max(1, screenHeight));
            changed = true;
        }
        if (hudX < 0.0f) {
            hudX = 0.0f;
            changed = true;
        }
        if (hudY < 0.0f) {
            hudY = 0.0f;
            changed = true;
        }
        return changed;
    }
}
