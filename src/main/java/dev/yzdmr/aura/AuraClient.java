package dev.yzdmr.aura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public final class AuraClient implements ClientModInitializer {
    private static KeyBinding openGui;
    private static int tick;

    @Override
    public void onInitializeClient() {
        AuraConfig.load();
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aura.open_gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G,
                KeyBinding.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) client.setScreen(new AuraScreen());

            if (client.world == null || client.player == null || !AuraConfig.enabled) return;

            // Keep the aura out of first-person view; show it in both third-person camera angles.
            if (client.options.getPerspective().isFirstPerson()) return;

            tick++;
            if (tick % 2 != 0) return;

            var player = client.player;
            double time = tick * 0.075;
            double pulse = 1.0 + Math.sin(time * 1.7) * 0.10;
            double baseRadius = 0.48 * pulse;

            // Three interlaced spirals create a fuller 3D shell around the player.
            for (int strand = 0; strand < 3; strand++) {
                var dust = new DustParticleEffect(AuraConfig.rgb, strand == 0 ? 1.65f : 1.25f);
                for (int i = 0; i < 5; i++) {
                    double progress = i / 5.0;
                    double angle = time + strand * (Math.PI * 2.0 / 3.0) + progress * Math.PI * 2.0;
                    double y = player.getY() + 0.12 + progress * 1.72;
                    double radius = baseRadius + Math.sin(progress * Math.PI * 2.0 + time) * 0.07;
                    double x = player.getX() + Math.cos(angle) * radius;
                    double z = player.getZ() + Math.sin(angle) * radius;
                    client.particleManager.addParticle(dust, x, y, z,
                            Math.cos(angle) * 0.008, 0.018 + Math.sin(time + i) * 0.006,
                            Math.sin(angle) * 0.008);
                }
            }

            // A small orbiting crown and ankle ring add depth without flooding the screen.
            var crown = new DustParticleEffect(AuraConfig.rgb, 1.45f);
            for (int i = 0; i < 6; i++) {
                double angle = -time * 1.35 + i * (Math.PI * 2.0 / 6.0);
                double x = player.getX() + Math.cos(angle) * 0.39;
                double z = player.getZ() + Math.sin(angle) * 0.39;
                double y = player.getY() + 1.92 + Math.sin(time * 1.8 + i) * 0.045;
                client.particleManager.addParticle(crown, x, y, z,
                        Math.cos(angle) * 0.004, 0.006, Math.sin(angle) * 0.004);
            }

            var base = new DustParticleEffect(AuraConfig.rgb, 1.35f);
            for (int i = 0; i < 6; i++) {
                double angle = time * 1.25 + i * (Math.PI * 2.0 / 6.0);
                double x = player.getX() + Math.cos(angle) * 0.43;
                double z = player.getZ() + Math.sin(angle) * 0.43;
                client.particleManager.addParticle(base, x, player.getY() + 0.10, z,
                        Math.cos(angle) * 0.005, 0.008, Math.sin(angle) * 0.005);
            }
        });
    }
}
