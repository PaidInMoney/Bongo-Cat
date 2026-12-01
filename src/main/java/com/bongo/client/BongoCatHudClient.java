// SPDX-FileCopyrightText: 2026 PaidInMoney
//
// SPDX-License-Identifier: GPL-3.0-only

package com.bongo.client;

import com.bongo.config.ModConfig;
import com.bongo.facade.Mc;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class BongoCatHudClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModConfig.load();
        InputHandler.init();
        Mc.registerHud(new HudRenderer());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            InputHandler.tick();
            while (InputHandler.wasPressed(InputHandler.openEditorKey)) {
                Mc.setScreen(client, new HudEditorScreen(Mc.currentScreen(client)));
            }
        });
    }
}
