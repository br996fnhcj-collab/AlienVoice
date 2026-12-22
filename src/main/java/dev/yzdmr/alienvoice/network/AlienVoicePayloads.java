package dev.yzdmr.alienvoice.network;

import dev.yzdmr.alienvoice.AlienVoiceMod;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public final class AlienVoicePayloads {
    private AlienVoicePayloads() {}

    public record SpeakingC2S(boolean speaking) implements CustomPayload {
        public static final Id<SpeakingC2S> ID = new Id<>(Identifier.of(AlienVoiceMod.MOD_ID, "speaking"));
        public static final PacketCodec<RegistryByteBuf, SpeakingC2S> CODEC =
                PacketCodec.tuple(PacketCodecs.BOOLEAN, SpeakingC2S::speaking, SpeakingC2S::new);
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record SpeakingS2C(int entityId, boolean speaking) implements CustomPayload {
        public static final Id<SpeakingS2C> ID = new Id<>(Identifier.of(AlienVoiceMod.MOD_ID, "speaking_state"));
        public static final PacketCodec<RegistryByteBuf, SpeakingS2C> CODEC =
                PacketCodec.tuple(PacketCodecs.VAR_INT, SpeakingS2C::entityId,
                        PacketCodecs.BOOLEAN, SpeakingS2C::speaking, SpeakingS2C::new);
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }
}
