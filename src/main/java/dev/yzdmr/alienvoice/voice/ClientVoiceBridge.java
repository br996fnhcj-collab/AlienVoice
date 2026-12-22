package dev.yzdmr.alienvoice.voice;

/** Keeps the API callback independent from Minecraft client classes on dedicated servers. */
public final class ClientVoiceBridge {
    private ClientVoiceBridge() {}

    public static void updateSpeaking(boolean speaking) {
        try {
            Class<?> client = Class.forName("dev.yzdmr.alienvoice.client.VoiceStateClient");
            client.getMethod("updateSpeaking", boolean.class).invoke(null, speaking);
        } catch (ReflectiveOperationException ignored) {
            // The client entrypoint is absent on a dedicated server.
        }
    }
}
