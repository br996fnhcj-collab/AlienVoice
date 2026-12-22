package dev.yzdmr.aura;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

final class AuraConfig {
    static boolean enabled = true;
    static int rgb = 0x35D9FF;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("aura.properties");

    static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            enabled = Boolean.parseBoolean(p.getProperty("enabled", "true"));
            rgb = Integer.parseInt(p.getProperty("color", "35D9FF").replace("#", ""), 16) & 0xFFFFFF;
        } catch (IOException | NumberFormatException ignored) {
            enabled = true;
            rgb = 0x35D9FF;
        }
    }

    static void save() {
        Properties p = new Properties();
        p.setProperty("enabled", Boolean.toString(enabled));
        p.setProperty("color", String.format("%06X", rgb));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) { p.store(out, "Aura settings"); }
        } catch (IOException ignored) { }
    }

    private AuraConfig() { }
}
