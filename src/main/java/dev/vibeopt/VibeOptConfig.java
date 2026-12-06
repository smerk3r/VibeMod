package dev.vibeopt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.CloudStatus;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class VibeOptConfig {
    private static final Path FILE = Minecraft.getInstance().gameDirectory.toPath()
            .resolve("config").resolve("vibeopt.properties");

    public static boolean lowParticles = true;
    public static boolean noEntityShadows = true;
    public static boolean noClouds = false;
    public static boolean distantFoliageMode = true;
    public static int renderDistance = 10;

    private VibeOptConfig() {}

    public static void load() {
        Properties p = new Properties();
        if (!Files.exists(FILE)) return;
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            lowParticles = Boolean.parseBoolean(p.getProperty("lowParticles", "true"));
            noEntityShadows = Boolean.parseBoolean(p.getProperty("noEntityShadows", "true"));
            noClouds = Boolean.parseBoolean(p.getProperty("noClouds", "false"));
            distantFoliageMode = Boolean.parseBoolean(p.getProperty("distantFoliageMode", "true"));
            renderDistance = Math.max(2, Math.min(32, Integer.parseInt(p.getProperty("renderDistance", "10"))));
        } catch (IOException | NumberFormatException ignored) {
            // Keep defaults if the settings file cannot be read.
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("lowParticles", Boolean.toString(lowParticles));
        p.setProperty("noEntityShadows", Boolean.toString(noEntityShadows));
        p.setProperty("noClouds", Boolean.toString(noClouds));
        p.setProperty("distantFoliageMode", Boolean.toString(distantFoliageMode));
        p.setProperty("renderDistance", Integer.toString(renderDistance));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "VibeOpt configuration");
            }
        } catch (IOException ignored) {
            // Do not crash Minecraft if configuration cannot be saved.
        }
    }

    public static void apply(Minecraft client) {
        if (client.options == null) return;
        client.options.particles().set(lowParticles ? ParticleStatus.MINIMAL : ParticleStatus.ALL);
        client.options.entityShadows().set(!noEntityShadows);
        client.options.cloudStatus().set(noClouds ? CloudStatus.OFF : CloudStatus.FANCY);
        client.options.renderDistance().set(renderDistance);
        client.options.save();
    }
}
