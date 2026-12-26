package de.elicosmetics.mixin;

import de.elicosmetics.EliCosmetics;
import de.elicosmetics.Prefs;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Körperhaltungen für die Emotes. */
@Mixin(PlayerModel.class)
public class PlayerModelMixin {
    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V", at = @At("TAIL"))
    private void elicosmetics$pose(AvatarRenderState state, CallbackInfo ci) {
        int emote = EliCosmetics.emoteFor(state.id);
        if (emote == 0) return;
        HumanoidModel<?> m = (HumanoidModel<?>) (Object) this;
        float t = state.ageInTicks * Prefs.emoteSpeed();
        float s = (float) Math.sin(t * 0.5f), c = (float) Math.cos(t * 0.5f), fast = (float) Math.sin(t);
        m.rightArm.xRot = m.rightArm.yRot = m.rightArm.zRot = 0;
        m.leftArm.xRot = m.leftArm.yRot = m.leftArm.zRot = 0;
        switch (emote) {
            case 1 -> { // Limo: eine Hand am Lenkrad, eine lässig draußen
                m.rightLeg.xRot = m.leftLeg.xRot = -1.5f;
                m.rightLeg.yRot = 0.1f;
                m.leftLeg.yRot = -0.1f;
                m.rightArm.xRot = -1.2f + s * 0.08f;
                m.leftArm.zRot = -1.0f;
                m.head.xRot += Math.abs(s) * 0.2f;
            }
            case 2 -> {
                m.leftArm.xRot = -1.3f;
                m.leftArm.yRot = 0.4f;
                m.rightArm.xRot = -1.45f + fast * 0.3f;
                m.rightArm.yRot = (float) Math.cos(t) * 0.4f;
                m.head.zRot = s * 0.15f;
            }
            case 3 -> {
                m.head.xRot = 0.5f;
                m.head.yRot = -0.5f;
                m.rightArm.xRot = -1.7f;
                m.rightArm.yRot = -0.9f;
                m.leftArm.zRot = -2.0f;
            }
            case 4 -> m.rightArm.zRot = 2.5f + s * 0.4f;
            case 5 -> { // Floss: Arme schwingen seitlich, abwechselnd vor und hinter den Körper
                float swing = (float) Math.sin(t * 0.6f), front = Math.sin(t * 0.3f) > 0 ? -0.45f : 0.45f;
                m.rightArm.zRot = m.leftArm.zRot = swing * 0.9f;
                m.rightArm.xRot = front;
                m.leftArm.xRot = -front;
                m.rightLeg.zRot = m.leftLeg.zRot = -swing * 0.12f;
            }
            case 6 -> {
                m.rightArm.zRot = 2.6f + fast * 0.3f;
                m.leftArm.zRot = -2.6f - fast * 0.3f;
                m.head.xRot = -0.35f;
            }
            case 7 -> {
                m.rightArm.xRot = m.leftArm.xRot = -1.35f;
                m.rightArm.yRot = -0.35f - Math.abs(fast) * 0.35f;
                m.leftArm.yRot = -m.rightArm.yRot;
            }
            case 8 -> {
                m.rightArm.xRot = -2.3f;
                m.rightArm.yRot = -0.75f;
            }
            case 9 -> {
                m.rightArm.xRot = -2.1f;
                m.rightArm.yRot = -0.6f;
                m.head.xRot = 0.45f;
                m.head.yRot = s * 0.15f;
            }
            case 10 -> {
                m.rightArm.zRot = 1.57f;
                m.leftArm.zRot = -1.57f;
            }
            case 11 -> {
                m.rightArm.zRot = 1.3f;
                m.leftArm.zRot = -1.3f;
            }
            case 12 -> {
                m.rightArm.zRot = 2.9f;
                m.leftArm.zRot = -2.9f;
                m.rightLeg.zRot = 0.6f + s * 0.4f;
                m.leftLeg.zRot = -0.6f + c * 0.4f;
                m.rightLeg.xRot = c * 0.6f;
                m.leftLeg.xRot = -c * 0.6f;
            }
            case 13 -> {
                m.rightLeg.xRot = m.leftLeg.xRot = -1.45f;
                m.rightLeg.yRot = 0.7f;
                m.leftLeg.yRot = -0.7f;
                m.rightArm.xRot = m.leftArm.xRot = -0.55f;
                m.rightArm.zRot = 0.35f;
                m.leftArm.zRot = -0.35f;
                m.head.xRot = 0.15f;
            }
            case 14 -> {
                m.rightArm.xRot = -1.55f + s * 0.15f;
                m.leftArm.xRot = -1.55f - s * 0.15f;
                m.head.zRot = c * 0.35f;
            }
            default -> { // Roboter: ruckartige Stufen
                int step = (int) (t / 5) % 4;
                m.rightArm.xRot = step < 2 ? -1.57f : 0;
                m.leftArm.xRot = step == 1 || step == 2 ? -1.57f : 0;
                m.head.yRot = step % 2 == 0 ? 0.6f : -0.6f;
            }
        }
    }
}
