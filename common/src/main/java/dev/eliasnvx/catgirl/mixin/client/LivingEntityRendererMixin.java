package dev.eliasnvx.catgirl.mixin.client;

import dev.eliasnvx.catgirl.entity.CatSeat;
import dev.eliasnvx.catgirl.entity.neko.FisherNeko;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Seated players: one curled up in a cat bed is drawn lying down (the sleeping pose without vanilla sleeping: no time
 * skip, works by day), and neither the bed nor the box uses the riding pose; a fishing Fisher Neko sits.
 * <p>
 * {@code require = 0}: another mod may redirect the same call first, and then the pose is lost instead of the game
 * stopping at startup. The tint is not here: {@link dev.eliasnvx.catgirl.client.render.entity.TintedModels}.
 */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

    @Redirect(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isPassenger()Z", ordinal = 0), require = 0)
    private boolean catgirl$ridingPose(LivingEntity entity) {
        if (entity instanceof FisherNeko fisher && fisher.isFishing()) {
            return true;
        }
        return entity.isPassenger() && !CatSeat.inBed(entity) && !CatSeat.inBox(entity);
    }

    @Redirect(method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            "setupRotations"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasPose(Lnet/minecraft/world/entity/Pose;)Z"), require = 0)
    private boolean catgirl$lyingInBed(LivingEntity entity, Pose pose) {
        return entity.hasPose(pose) || pose == Pose.SLEEPING && CatSeat.inBed(entity);
    }

    @Redirect(method = {"render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            "setupRotations"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getBedOrientation()Lnet/minecraft/core/Direction;"), require = 0)
    private Direction catgirl$bedFacing(LivingEntity entity) {
        return CatSeat.inBed(entity) ? Direction.fromYRot(entity.getYRot()) : entity.getBedOrientation();
    }
}
