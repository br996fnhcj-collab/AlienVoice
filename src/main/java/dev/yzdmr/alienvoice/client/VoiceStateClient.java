package dev.yzdmr.alienvoice.client;

import net.minecraft.client.Minecraft;

public final class VoiceStateClient {
    private static volatile boolean speaking;
    private static volatile long lastVoiceAt;

    private VoiceStateClient() {}

    public static void updateSpeaking(boolean active) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;
        if (active) {
            speaking = true;
            lastVoiceAt = System.currentTimeMillis();
        }
    }

    public static void tick() {
        if (speaking && System.currentTimeMillis() - lastVoiceAt > 180L) {
            speaking = false;
        }
    }

    public static boolean isSpeaking() { return speaking; }
}
