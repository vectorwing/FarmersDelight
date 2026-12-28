package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.registry.ModEffects;

@Mixin(Player.class)
public abstract class NourishmentAlwaysEatMixin extends LivingEntity
{
	@Shadow protected FoodData foodData;

	protected NourishmentAlwaysEatMixin(EntityType<? extends LivingEntity> entityType, Level level) {
		super(entityType, level);
	}

	@ModifyReturnValue(method = "canEat", at = @At("TAIL"))
	private boolean fd$alwaysEatUnderNourishmentEffect(boolean original) {
		return original || (this.hasEffect(ModEffects.NOURISHMENT) && this.foodData.getSaturationLevel() < 20.0F);
	}
}
