package vectorwing.farmersdelight.integration.appleskin.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import squeek.appleskin.helpers.FoodHelper;
import vectorwing.farmersdelight.common.utility.FoodUtils;

@Mixin(FoodHelper.class)
public abstract class AppleSkinNourishmentCheckMixin {
	@ModifyExpressionValue(
		method = "canConsume",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/food/FoodProperties;canAlwaysEat()Z"))
	private static boolean fd$checkFoodEffectsAndSaturation(boolean original, @Local Player player, @Local FoodProperties food) {
		return original || FoodUtils.canEatAndNourish(player, food);
	}
}
