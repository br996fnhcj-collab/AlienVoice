package dev.yzdmr.alienvoice.network;

import dev.yzdmr.alienvoice.AlienVoiceMod;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public final class AlienVoiceNetworking {
    private static final Map<UUID, Long> ACTIVE_UNTIL = new HashMap<>();
    private static final long SERVER_TIMEOUT_MS = 900L;

    private AlienVoiceNetworking() {}

    public static void register() {
        PayloadTypeRegistry.playC2S().register(AlienVoicePayloads.SpeakingC2S.ID, AlienVoicePayloads.SpeakingC2S.CODEC);
        PayloadTypeRegistry.playS2C().register(AlienVoicePayloads.SpeakingS2C.ID, AlienVoicePayloads.SpeakingS2C.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(AlienVoicePayloads.SpeakingC2S.ID, (payload, context) -> {
            ServerPlayerEntity sender = context.player();
            int entityId = sender.getId();
            if (payload.speaking()) {
                ACTIVE_UNTIL.put(sender.getUuid(), System.currentTimeMillis() + SERVER_TIMEOUT_MS);
                broadcast(sender, entityId, true);
            } else {
                ACTIVE_UNTIL.remove(sender.getUuid());
                broadcast(sender, entityId, false);
            }
        });

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                if (ACTIVE_UNTIL.containsKey(player.getUuid())) {
                    ServerPlayNetworking.send(handler.player,
                            new AlienVoicePayloads.SpeakingS2C(player.getId(), true));
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            ACTIVE_UNTIL.remove(handler.player.getUuid());
            broadcast(handler.player, handler.player.getId(), false);
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            long now = System.currentTimeMillis();
            Iterator<Map.Entry<UUID, Long>> iterator = ACTIVE_UNTIL.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<UUID, Long> entry = iterator.next();
                if (entry.getValue() < now) {
                    ServerPlayerEntity player = server.getPlayerManager().getPlayer(entry.getKey());
                    iterator.remove();
                    if (player != null) broadcast(player, player.getId(), false);
                }
            }
        });
        AlienVoiceMod.LOGGER.info("AlienVoice networking registered.");
    }

    private static void broadcast(ServerPlayerEntity source, int entityId, boolean speaking) {
        if (source.getServer() == null) return;
        AlienVoicePayloads.SpeakingS2C packet = new AlienVoicePayloads.SpeakingS2C(entityId, speaking);
        for (ServerPlayerEntity player : source.getServer().getPlayerManager().getPlayerList()) {
            ServerPlayNetworking.send(player, packet);
        }
    }
}
