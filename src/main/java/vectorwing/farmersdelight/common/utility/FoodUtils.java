package vectorwing.farmersdelight.common.utility;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class FoodUtils
{
	/**
	 * Check whether the player should eat the food that has the nourishment effect.
	 * <p>The always-eat override mechanic is mainly used for quick healing that can happen without a full hunger bar under the effect as long as you have saturation to spend.
	 * This check is made to prevent over-eating that the saturation will just overflow.<p/>
	 */
	public static boolean canEatAndNourish(Player player, FoodProperties food) {
		return player.getFoodData().getSaturationLevel() < 20.0F && food.effects().stream().anyMatch(e -> e.effect().is(ModEffects.NOURISHMENT));
	}
}
