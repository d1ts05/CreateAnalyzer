package com.zivalez.createanalyzer;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CreateAnalyzer.MOD_ID)
public class CreateAnalyzer {
    public static final String MOD_ID = "createanalyzer";
    public static final Logger LOGGER = LoggerFactory.getLogger(CreateAnalyzer.class);

    public CreateAnalyzer(IEventBus modEventBus) {
        LOGGER.info("Create Analyzer initializing...");
        
        // Register client setup
        modEventBus.addListener(this::clientSetup);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("Create Analyzer client setup complete!");
    }
}
