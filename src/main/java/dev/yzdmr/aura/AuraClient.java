package dev.yzdmr.aura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;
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
            tick++;
            if (tick % 2 != 0) return;
            var player = client.player;
            float red = ((AuraConfig.rgb >> 16) & 255) / 255.0f;
            float green = ((AuraConfig.rgb >> 8) & 255) / 255.0f;
            float blue = (AuraConfig.rgb & 255) / 255.0f;
            var effect = new DustParticleEffect(new Vector3f(red, green, blue), 1.15f);
            double radius = 0.62;
            for (int i = 0; i < 8; i++) {
                double angle = (tick * 0.11) + (Math.PI * 2.0 * i / 8.0);
                double x = player.getX() + Math.cos(angle) * radius;
                double z = player.getZ() + Math.sin(angle) * radius;
                double y = player.getY() + 0.18 + ((i * 37 + tick * 3) % 175) / 100.0;
                client.world.addParticle(effect, x, y, z,
                        Math.cos(angle) * 0.006, 0.012, Math.sin(angle) * 0.006);
            }
        });
    }
}
