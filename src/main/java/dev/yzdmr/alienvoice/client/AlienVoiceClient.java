package dev.yzdmr.alienvoice.client;

import net.fabricmc.api.ClientModInitializer;
import dev.yzdmr.alienvoice.AlienVoiceMod;

public final class AlienVoiceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AlienVoiceMod.LOGGER.info("AlienVoice client initialized.");
    }
}
