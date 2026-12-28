package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.utility.FoodUtils;

@Mixin(Item.class)
public abstract class EdibleItemNourishmentCheckMixin {
	@ModifyExpressionValue(
		method = "use",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/food/FoodProperties;canAlwaysEat()Z"))
	private boolean fd$checkFoodEffectsAndSaturation(boolean original, @Local Player player, @Local FoodProperties food) {
		return original || FoodUtils.canEatAndNourish(player, food);
	}
}
