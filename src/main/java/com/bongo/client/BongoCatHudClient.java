package com.bongo.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class BongoCatHudClient implements ClientModInitializer {
    
    @Override
    public void onInitializeClient() {
        com.bongo.config.ModConfig.load();
        
        InputHandler.init();
        
        HudRenderCallback.EVENT.register(new HudRenderer());
        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            InputHandler.tick();
            
            while (InputHandler.openEditorKey.wasPressed()) {
                client.setScreen(new HudEditorScreen(client.currentScreen));
            }
        });
    }
}
