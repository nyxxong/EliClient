package de.elicosmetics.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import de.elicosmetics.EliCosmetics;
import de.elicosmetics.Prefs;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Bewegungen des ganzen Körpers. */
@Mixin(AvatarRenderer.class)
public class AvatarRendererMixin {
    @Inject(method = "setupRotations(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V",
            at = @At("TAIL"))
    private void elicosmetics$move(AvatarRenderState state, PoseStack pose, float bodyRot, float scale, CallbackInfo ci) {
        float t = state.ageInTicks * Prefs.emoteSpeed();
        switch (EliCosmetics.emoteFor(state.id)) {
            case 1 -> { // Hydraulik um die Hinterachse, weich beschleunigt
                float hop = Math.max(0, (float) Math.sin(t * 0.3f));
                pose.translate(0, 0.2f, 0.7f);
                pose.mulPose(Axis.XP.rotation(hop * hop * 0.36f));
                pose.translate(0, -0.2f, -0.7f);
            }
            case 6 -> pose.translate(0, Math.abs((float) Math.sin(t * 0.4f)) * 0.35f, 0);
            case 11 -> pose.mulPose(Axis.YP.rotation(t * 0.45f));
            case 12 -> { // auf dem Kopf drehen
                pose.mulPose(Axis.YP.rotation(t * 0.35f));
                pose.translate(0, 1.85f, 0);
                pose.mulPose(Axis.ZP.rotation((float) Math.PI));
            }
            case 13 -> pose.translate(0, -0.15f + (float) Math.sin(t * 0.08f) * 0.2f, 0);
            default -> {
            }
        }
    }
}
