package de.elicosmetics;

public class HubScreen extends FlatScreen {
    public HubScreen() {
        super("Menü", 370, 258);
    }

    @Override
    protected void init() {
        super.init();
        tile(10, 26, 85, "✦ Cosmetics", false, () -> minecraft.setScreen(new CosmeticsScreen()));
        tile(98, 26, 85, "♫ Emotes", false, () -> minecraft.setScreen(new EmoteScreen()));
        tile(187, 26, 85, "◆ Erze", false, () -> minecraft.setScreen(new OreScreen()));
        tile(275, 26, 85, "⚙ Optionen", false, () -> minecraft.setScreen(new OptionsScreen()));
        tile(10, 49, 40, "-10", false, () -> Modules.changeFov(-10));
        String fov = Modules.fov == 0 ? "FOV: normal" : "FOV: " + Modules.fov + " (Klick = Reset)";
        tile(54, 49, 262, fov, Modules.fov != 0, () -> {
            Modules.fov = 0;
            Modules.save();
        });
        tile(320, 49, 40, "+10", false, () -> Modules.changeFov(10));
        for (int i = 0; i < Modules.NAMES.length; i++) {
            int module = i;
            tile(10 + (i % 3) * 118, 74 + (i / 3) * 22, 114, Modules.NAMES[i], Modules.on(i), () -> Modules.toggle(module));
        }
    }
}
