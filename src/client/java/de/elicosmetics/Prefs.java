package de.elicosmetics;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class Prefs {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("elicosmetics-prefs.txt");
    public static final int[] ZOOMS = {2, 4, 6, 10}, RANGES = {16, 24, 32};
    public static final float[] SPEEDS = {0.5f, 1, 1.5f, 2};
    public static final int[] HUD_COLORS = {0xFFFFFFFF, 0xFFFFD700, 0xFF55DDFF, 0xFF66FF77, 0xFFFF66AA};
    public static final String[] HUD_COLOR_NAMES = {"Weiß", "Gold", "Blau", "Grün", "Pink"};
    public static int zoom = 1, range = 1, speed = 1, hudColor, hudRight, hudNoBg, ores;

    public static float emoteSpeed() {
        return SPEEDS[speed];
    }

    public static void save() {
        try {
            Files.writeString(FILE, zoom + " " + range + " " + speed + " " + hudColor + " " + hudRight + " " + hudNoBg + " " + ores);
        } catch (Exception ignored) {
        }
    }

    public static void load() {
        try {
            String[] s = Files.readString(FILE).trim().split(" ");
            zoom = Integer.parseInt(s[0]) % ZOOMS.length;
            range = Integer.parseInt(s[1]) % RANGES.length;
            speed = Integer.parseInt(s[2]) % SPEEDS.length;
            hudColor = Integer.parseInt(s[3]) % HUD_COLORS.length;
            hudRight = Integer.parseInt(s[4]);
            hudNoBg = Integer.parseInt(s[5]);
            ores = Integer.parseInt(s[6]);
        } catch (Exception ignored) {
        }
    }
}
