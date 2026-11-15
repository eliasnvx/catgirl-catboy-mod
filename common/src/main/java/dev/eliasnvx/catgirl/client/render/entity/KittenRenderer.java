package dev.eliasnvx.catgirl.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.eliasnvx.catgirl.client.render.ARGB32;
import dev.eliasnvx.catgirl.cosmetic.Coat;
import dev.eliasnvx.catgirl.entity.neko.Kitten;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Cat;

/**
 * Kitten: the vanilla cat model and renderer (sitting, lying, collar), with the vanilla coat texture closest to its
 * mod coat (referenced, not shipped). Pink and Neon have no vanilla coat: the white one, tinted.
 */
public final class KittenRenderer extends CatRenderer {

    private final TintedModels.TintedCat tinted;

    public KittenRenderer(EntityRendererProvider.Context context) {
        super(context);
        tinted = new TintedModels.TintedCat(context.bakeLayer(ModelLayers.CAT));
        model = tinted;
    }

    @Override
    public void render(Cat cat, float yaw, float partialTick, PoseStack pose, MultiBufferSource buffers, int light) {
        Coat coat = cat instanceof Kitten kitten ? kitten.coat() : Coat.DEFAULT;
        tinted.tint = coat == Coat.PINK || coat == Coat.NEON ? ARGB32.opaque(coat.color(Coat.Part.MAIN)) : TintedModels.NO_TINT;
        super.render(cat, yaw, partialTick, pose, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(Cat cat) {
        return cat instanceof Kitten kitten ? texture(vanillaCoat(kitten.coat())) : super.getTextureLocation(cat);
    }

    private static String vanillaCoat(Coat coat) {
        return switch (coat) {
            case BLACK -> "all_black";
            case GINGER -> "red";
            case GRAY -> "british_shorthair";
            case SIAMESE -> "siamese";
            case CALICO -> "calico";
            case WHITE, PINK, NEON -> "white";
        };
    }

    private static ResourceLocation texture(String coat) {
        return new ResourceLocation("textures/entity/cat/" + coat + ".png");
    }
}
