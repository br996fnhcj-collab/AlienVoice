package dev.yzdmr.alienvoice.client;

import dev.yzdmr.alienvoice.AlienVoiceMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class AlienVoiceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> VoiceStateClient.tick());
        AlienVoiceMod.LOGGER.info("AlienVoice client initialized.");
    }
}
