package dev.eliasnvx.catgirl.mixin.client;

import dev.eliasnvx.catgirl.client.CosmeticsPanel;
import dev.eliasnvx.catgirl.menu.CosmeticsLayout;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Status effects are listed right of the inventory; with the cosmetics panel there, they move right of the panel.
 * Both methods start with {@code int x = leftPos + imageWidth + 2}; the panel's width is added to that local where
 * it's first stored. Added, not replaced: other mods with a panel there (Cozy Christmas) can shift it too, where a
 * second {@code @Redirect} on the same {@code imageWidth} read stopped the game at startup. Only the first store:
 * Forge and NeoForge store it again from their effects event, which already saw the shifted value. Plain Mixin, no
 * MixinExtras: Forge 47 doesn't ship it.
 */
@Mixin(EffectRenderingInventoryScreen.class)
public abstract class EffectRenderingInventoryScreenMixin {

    @ModifyVariable(method = "canSeeEffects", at = @At(value = "STORE", ordinal = 0), index = 1)
    private int catgirl$besidePanel(int x) {
        return shifted(x);
    }

    @ModifyVariable(method = "renderEffects", at = @At(value = "STORE", ordinal = 0), index = 4)
    private int catgirl$effectsBesidePanel(int x) {
        return shifted(x);
    }

    private int shifted(int x) {
        return CosmeticsPanel.visible((EffectRenderingInventoryScreen<?>) (Object) this)
                ? x + CosmeticsLayout.GAP + CosmeticsLayout.WIDTH : x;
    }
}
