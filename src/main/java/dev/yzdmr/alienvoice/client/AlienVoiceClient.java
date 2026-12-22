package dev.yzdmr.alienvoice.client;

import dev.yzdmr.alienvoice.AlienVoiceMod;
import dev.yzdmr.alienvoice.client.render.AlienFeatureRenderer;
import dev.yzdmr.alienvoice.network.AlienVoicePayloads;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;

@SuppressWarnings({"rawtypes", "unchecked"})
public final class AlienVoiceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(AlienVoicePayloads.SpeakingS2C.ID,
                (payload, context) -> context.client().execute(
                        () -> VoiceStateClient.receiveRemoteState(payload.entityId(), payload.speaking())));

        ClientTickEvents.END_CLIENT_TICK.register(client -> VoiceStateClient.tick());

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityRenderer instanceof PlayerEntityRenderer<?> playerRenderer) {
                        registrationHelper.register(new AlienFeatureRenderer(
                                (FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel>) playerRenderer));
                    }
                });

        AlienVoiceMod.LOGGER.info("AlienVoice client initialized with alien player renderer.");
    }
}
