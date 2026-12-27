package vectorwing.farmersdelight.common.mixin.appleskin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import squeek.appleskin.client.HUDOverlayHandler;
import vectorwing.farmersdelight.common.extension.FoodDataExtension;
import vectorwing.farmersdelight.common.registry.ModEffects;

// TODO: I forgot that this does not sync to client lol
//  Also this looks real messy that I don't really want to keep this in the final PR, probably just cancel the event?
//  Why the hell does the event only allow you to cancel it? Not even give your the info of the player or let you set the actual rendered value.
@Mixin(HUDOverlayHandler.ExhaustionOverlay.class)
public abstract class AppleSkinNourishmentExhaustionMixin {
	// @ModifyExpressionValue(
	// 	method = "render",
	// 	at = @At(
	// 		value = "INVOKE",
	// 		target = "Lnet/minecraft/world/food/FoodData;getExhaustionLevel()F"))
	// private float fd$applyForced(float original, Minecraft mc, Player player) {
	// 	return player.hasEffect(ModEffects.NOURISHMENT) ? ((FoodDataExtension) player.getFoodData()).fd$getForcedExhaustion() : original;
	// }
}
