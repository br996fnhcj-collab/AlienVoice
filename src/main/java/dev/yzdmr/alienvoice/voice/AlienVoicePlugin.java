package dev.yzdmr.alienvoice.voice;

import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientSoundEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;

public final class AlienVoicePlugin implements VoicechatPlugin {
    @Override
    public String getPluginId() {
        return "alienvoice";
    }

    @Override
    public void registerEvents(EventRegistration registration) {
        registration.registerEvent(ClientSoundEvent.class, this::onClientSound);
    }

    private void onClientSound(ClientSoundEvent event) {
        short[] samples = event.getRawAudio();
        if (samples == null || samples.length == 0) return;
        double sum = 0.0;
        for (short sample : samples) {
            double normalized = sample / 32768.0;
            sum += normalized * normalized;
        }
        double rms = Math.sqrt(sum / samples.length);
        ClientVoiceBridge.updateSpeaking(rms > 0.012);
    }
}
