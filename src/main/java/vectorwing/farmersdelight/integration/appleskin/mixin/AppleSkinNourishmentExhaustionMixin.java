package vectorwing.farmersdelight.integration.appleskin.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import squeek.appleskin.client.HUDOverlayHandler;
import vectorwing.farmersdelight.common.registry.ModEffects;

@Mixin(HUDOverlayHandler.ExhaustionOverlay.class)
public abstract class AppleSkinNourishmentExhaustionMixin
{
	@ModifyExpressionValue(
		method = "render",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/food/FoodData;getExhaustionLevel()F"))
	private float fd$applyForced(float original, Minecraft mc, Player player) {
		return player.hasEffect(ModEffects.NOURISHMENT) ? player.getFoodData().fd$getForcedExhaustionLevel() : original;
	}
}
