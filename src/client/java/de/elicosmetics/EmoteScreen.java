package de.elicosmetics;

public class EmoteScreen extends FlatScreen {
    private static final String[] NAMES = {"Luxus-Limo", "Money Spread", "Dab", "Winken", "Floss", "Jubeln",
            "Klatschen", "Salutieren", "Facepalm", "T-Pose", "Kreisel", "Breakdance", "Meditieren", "Zombie", "Roboter"};

    public EmoteScreen() {
        super("Emotes", 370, 192);
    }

    @Override
    protected void init() {
        super.init();
        back();
        for (int i = 0; i < NAMES.length; i++) {
            int emote = i + 1;
            tile(10 + (i % 3) * 118, 28 + (i / 3) * 22, 114, NAMES[i], EliCosmetics.ownEmote() == emote, () -> {
                EliCosmetics.playEmote(emote);
                onClose();
            });
        }
        tile(10, 140, 350, "■ Stopp", false, () -> {
            EliCosmetics.playEmote(0);
            onClose();
        });
    }
}
