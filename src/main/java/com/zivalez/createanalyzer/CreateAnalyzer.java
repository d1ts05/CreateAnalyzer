package com.zivalez.createanalyzer;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@Mod(CreateAnalyzer.MOD_ID)
public class CreateAnalyzer {
    public static final String MOD_ID = "createanalyzer";

    public CreateAnalyzer() {
        // init common if needed
    }

    @EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModBus {
        @SubscribeEvent
        public static void onClientSetup(final FMLClientSetupEvent event) {
            // Register HUD overlay, keybinds, etc.
        }
    }
}
