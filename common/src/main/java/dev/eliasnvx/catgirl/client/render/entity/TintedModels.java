package dev.eliasnvx.catgirl.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.eliasnvx.catgirl.client.render.ARGB32;
import net.minecraft.client.model.CatModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cat;

/**
 * Models that multiply the color they are drawn with by a tint their renderer sets. 1.20.1 has no tint hook, and a
 * mixin on the {@code renderToBuffer} call in {@code LivingEntityRenderer.render} broke the game at startup next to
 * other mods that redirect the same call: the tint lives in our own models instead.
 */
public final class TintedModels {

    public static final int NO_TINT = 0xFFFFFFFF;

    private TintedModels() {
    }

    /** The vanilla cat model. */
    public static final class TintedCat extends CatModel<Cat> {
        /** ARGB, set by the renderer before each draw. Render thread only. */
        public int tint = NO_TINT;

        public TintedCat(ModelPart root) {
            super(root);
        }

        @Override
        public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float red, float green,
                                   float blue, float alpha) {
            super.renderToBuffer(pose, buffer, light, overlay, red * ARGB32.redF(tint), green * ARGB32.greenF(tint),
                    blue * ARGB32.blueF(tint), alpha * ARGB32.alphaF(tint));
        }
    }

    /** The player-shaped model. */
    public static final class TintedHumanoid<T extends LivingEntity> extends HumanoidModel<T> {
        /** ARGB. Render thread only. */
        public int tint = NO_TINT;

        public TintedHumanoid(ModelPart root) {
            super(root);
        }

        @Override
        public void renderToBuffer(PoseStack pose, VertexConsumer buffer, int light, int overlay, float red, float green,
                                   float blue, float alpha) {
            super.renderToBuffer(pose, buffer, light, overlay, red * ARGB32.redF(tint), green * ARGB32.greenF(tint),
                    blue * ARGB32.blueF(tint), alpha * ARGB32.alphaF(tint));
        }
    }
}
