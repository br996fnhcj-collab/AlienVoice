package dev.yzdmr.alienvoice.client;

import dev.yzdmr.alienvoice.network.AlienVoicePayloads;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class VoiceStateClient {
    private static volatile long lastLocalVoiceAt;
    private static volatile boolean localSpeaking;
    private static boolean lastSentState;
    private static long lastHeartbeatAt;
    private static final Map<Integer, Long> REMOTE_SPEAKERS = new ConcurrentHashMap<>();
    private static final long LOCAL_HANG_TIME_MS = 260L;
    private static final long REMOTE_TIMEOUT_MS = 1400L;
    private static final long HEARTBEAT_MS = 300L;

    private VoiceStateClient() {}

    // Called by Simple Voice Chat's audio callback. No Minecraft client calls occur on this thread.
    public static void updateSpeaking(boolean active) {
        if (active) {
            lastLocalVoiceAt = System.currentTimeMillis();
            localSpeaking = true;
        }
    }

    public static void receiveRemoteState(int entityId, boolean speaking) {
        if (speaking) REMOTE_SPEAKERS.put(entityId, System.currentTimeMillis());
        else REMOTE_SPEAKERS.remove(entityId);
    }

    public static boolean isSpeaking(int entityId) {
        Minecraft client = Minecraft.getInstance();
        if (client.player != null && entityId == client.player.getId()) {
            return localSpeaking;
        }
        Long last = REMOTE_SPEAKERS.get(entityId);
        return last != null && System.currentTimeMillis() - last <= REMOTE_TIMEOUT_MS;
    }

    public static void tick() {
        long now = System.currentTimeMillis();
        if (localSpeaking && now - lastLocalVoiceAt > LOCAL_HANG_TIME_MS) {
            localSpeaking = false;
        }
        if (localSpeaking != lastSentState || (localSpeaking && now - lastHeartbeatAt >= HEARTBEAT_MS)) {
            if (ClientPlayNetworking.canSend(AlienVoicePayloads.SpeakingC2S.ID)) {
                ClientPlayNetworking.send(new AlienVoicePayloads.SpeakingC2S(localSpeaking));
                lastSentState = localSpeaking;
                lastHeartbeatAt = now;
            }
        }
        REMOTE_SPEAKERS.entrySet().removeIf(entry -> now - entry.getValue() > REMOTE_TIMEOUT_MS);
    }
}
