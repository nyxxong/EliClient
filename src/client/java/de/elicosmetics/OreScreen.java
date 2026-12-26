package de.elicosmetics;

public class OreScreen extends FlatScreen {
    public OreScreen() {
        super("Erz-Anzeige", 370, 192);
    }

    @Override
    protected void init() {
        super.init();
        back();
        if (!Ores.allowed()) {
            tile(10, 60, 350, "Nur in eigenen Welten verfügbar", false, () -> {
            });
            return;
        }
        for (int i = 0; i < Ores.NAMES.length; i++) {
            int bit = 1 << i;
            tile(10 + (i % 3) * 118, 28 + (i / 3) * 22, 114, Ores.NAMES[i], (Prefs.ores & bit) != 0, () -> {
                Prefs.ores ^= bit;
                Prefs.save();
                Ores.rescan();
            });
        }
        tile(10, 140, 350, "Alle aus", false, () -> {
            Prefs.ores = 0;
            Prefs.save();
            Ores.rescan();
        });
    }
}
