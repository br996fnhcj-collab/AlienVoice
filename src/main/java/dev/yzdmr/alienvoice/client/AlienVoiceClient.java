package dev.yzdmr.alienvoice.client;

import dev.yzdmr.alienvoice.AlienVoiceMod;
import dev.yzdmr.alienvoice.network.AlienVoicePayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public final class AlienVoiceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(AlienVoicePayloads.SpeakingS2C.ID,
                (payload, context) -> context.client().execute(
                        () -> VoiceStateClient.receiveRemoteState(payload.entityId(), payload.speaking())));
        ClientTickEvents.END_CLIENT_TICK.register(client -> VoiceStateClient.tick());
        AlienVoiceMod.LOGGER.info("AlienVoice client initialized.");
    }
}
