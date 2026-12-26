package de.elicosmetics;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Markiert ausgewählte Erze durch Wände. Nur in eigenen Welten. */
public class Ores {
    public static final String[] NAMES = {"Diamant", "Tiefen-Diamant", "Eisen", "Tiefen-Eisen", "Gold", "Tiefen-Gold",
            "Smaragd", "Tiefen-Smaragd", "Antiker Schrott", "Redstone", "Tiefen-Redstone", "Lapis", "Tiefen-Lapis",
            "Kupfer", "Kohle"};
    private static final Block[] BLOCKS = {Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE, Blocks.IRON_ORE,
            Blocks.DEEPSLATE_IRON_ORE, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE, Blocks.EMERALD_ORE,
            Blocks.DEEPSLATE_EMERALD_ORE, Blocks.ANCIENT_DEBRIS, Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE, Blocks.COPPER_ORE, Blocks.COAL_ORE};
    private static final int[] COLORS = {0x44EEFF, 0x2299FF, 0xE8C0A0, 0xC09070, 0xFFD700, 0xCC9900, 0x33FF66,
            0x11AA44, 0xAA6655, 0xFF3333, 0xBB1111, 0x4466FF, 0x2233BB, 0xFF8833, 0x999999};

    private record Hit(BlockPos pos, int ore, double distance) {
    }

    private static List<Hit> hits = List.of();
    private static int timer;

    public static boolean allowed() {
        return Minecraft.getInstance().hasSingleplayerServer();
    }

    public static void rescan() {
        timer = 0;
    }

    public static void tick(Minecraft mc) {
        if (!allowed() || Prefs.ores == 0 || mc.level == null) {
            hits = List.of();
            return;
        }
        if (timer-- > 0) return;
        timer = 30;
        int r = Prefs.RANGES[Prefs.range];
        BlockPos center = mc.player.blockPosition();
        var pos = new BlockPos.MutableBlockPos();
        List<Hit> found = new ArrayList<>();
        for (int x = -r; x <= r; x++)
            for (int y = -r; y <= r; y++)
                for (int z = -r; z <= r; z++) {
                    var state = mc.level.getBlockState(pos.set(center.getX() + x, center.getY() + y, center.getZ() + z));
                    if (state.isAir()) continue;
                    for (int i = 0; i < BLOCKS.length; i++) {
                        if ((Prefs.ores & 1 << i) != 0 && state.is(BLOCKS[i])) {
                            found.add(new Hit(pos.immutable(), i, x * x + y * y + z * z));
                        }
                    }
                }
        found.sort(Comparator.comparingDouble(Hit::distance));
        hits = found.size() > 150 ? found.subList(0, 150) : found;
    }

    public static void draw(GuiGraphics g, float partial) {
        Minecraft mc = Minecraft.getInstance();
        if (hits.isEmpty() || !allowed() || mc.player == null || mc.options.hideGui
                || !mc.options.getCameraType().isFirstPerson()) return;
        Vec3 eye = mc.player.getEyePosition(partial);
        float pitch = mc.player.getViewXRot(partial), yaw = mc.player.getViewYRot(partial);
        Vec3 forward = Vec3.directionFromRotation(pitch, yaw);
        Vec3 right = Vec3.directionFromRotation(0, yaw + 90);
        Vec3 up = right.cross(forward);
        double scale = g.guiHeight() / 2.0 / Math.tan(Math.toRadians(Modules.currentFov) / 2);
        boolean first = true;
        for (Hit hit : hits) {
            Vec3 d = Vec3.atCenterOf(hit.pos).subtract(eye);
            double depth = d.dot(forward);
            if (depth < 0.2) continue;
            int x = (int) (g.guiWidth() / 2.0 + d.dot(right) / depth * scale);
            int y = (int) (g.guiHeight() / 2.0 - d.dot(up) / depth * scale);
            int s = (int) Math.max(2, Math.min(30, scale / depth / 2));
            int c = 0xFF000000 | COLORS[hit.ore];
            g.fill(x - s, y - s, x + s, y - s + 1, c);
            g.fill(x - s, y + s - 1, x + s, y + s, c);
            g.fill(x - s, y - s, x - s + 1, y + s, c);
            g.fill(x + s - 1, y - s, x + s, y + s, c);
            if (first) {
                g.drawCenteredString(mc.font, NAMES[hit.ore] + " " + (int) d.length() + "m", x, y - s - 10, c);
                first = false;
            }
        }
    }
}
