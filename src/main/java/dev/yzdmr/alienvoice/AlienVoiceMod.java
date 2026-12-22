package dev.yzdmr.alienvoice;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AlienVoiceMod implements ModInitializer {
    public static final String MOD_ID = "alienvoice";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("AlienVoice common initializer loaded.");
    }
}
