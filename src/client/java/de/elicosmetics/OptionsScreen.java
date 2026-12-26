package de.elicosmetics;

public class OptionsScreen extends FlatScreen {
    public OptionsScreen() {
        super("Einstellungen", 260, 192);
    }

    private void option(int row, String text, Runnable action) {
        tile(10, 28 + row * 22, 240, text, false, () -> {
            action.run();
            Prefs.save();
            Ores.rescan();
        });
    }

    @Override
    protected void init() {
        super.init();
        back();
        option(0, "Zoom-Stärke: " + Prefs.ZOOMS[Prefs.zoom] + "x", () -> Prefs.zoom = (Prefs.zoom + 1) % Prefs.ZOOMS.length);
        option(1, "Emote-Tempo: " + Prefs.emoteSpeed() + "x", () -> Prefs.speed = (Prefs.speed + 1) % Prefs.SPEEDS.length);
        option(2, "HUD-Farbe: " + Prefs.HUD_COLOR_NAMES[Prefs.hudColor],
                () -> Prefs.hudColor = (Prefs.hudColor + 1) % Prefs.HUD_COLORS.length);
        option(3, "HUD-Seite: " + (Prefs.hudRight == 1 ? "rechts" : "links"), () -> Prefs.hudRight ^= 1);
        option(4, "HUD-Hintergrund: " + (Prefs.hudNoBg == 1 ? "aus" : "an"), () -> Prefs.hudNoBg ^= 1);
        option(5, "Erz-Reichweite: " + Prefs.RANGES[Prefs.range] + " Blöcke",
                () -> Prefs.range = (Prefs.range + 1) % Prefs.RANGES.length);
    }
}
