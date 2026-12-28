package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.common.extension.FoodDataExtension;
import vectorwing.farmersdelight.common.registry.ModEffects;

@Mixin(FoodData.class)
public abstract class NourishmentFoodDataMixin implements FoodDataExtension
{
	@Shadow private float exhaustionLevel;
	// So we force-reset the exhaustion like before and add this every time after if when the player has the effect.
	// Saved in NBT because this only applies at the beninging of the tick,
	// which you might just close the game right after getting the effect that it closes before this takes effect.
	@Unique private float fd$forcedExhaustionLevel;

	@Inject(method = "tick", at = @At("HEAD"))
	private void fd$forceExhaustion(Player player, CallbackInfo ci) {
		if (player.hasEffect(ModEffects.NOURISHMENT))
			this.exhaustionLevel = this.fd$forcedExhaustionLevel;
	}

	@ModifyArg(
		method = "tick",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/food/FoodData;addExhaustion(F)V"),
		order = 5000) // Set to something very late due to only being used to save the values.
	private float fd$applyChangesToForced(float exhaustion) {
		this.fd$addForcedExhaustion(exhaustion);
		return exhaustion;
	}

	@Definition(
		id = "difficulty",
		local = @Local(
			type = Difficulty.class))
	@Definition(
		id = "PEACEFUL",
		field = "Lnet/minecraft/world/Difficulty;PEACEFUL:Lnet/minecraft/world/Difficulty;")
	@Expression("difficulty != PEACEFUL")
	@ModifyExpressionValue(method = "tick", at = @At("MIXINEXTRAS:EXPRESSION"))
	private boolean fd$hungerFreeHealWhenNourished(boolean original, Player player) {
		return original && !player.hasEffect(ModEffects.NOURISHMENT);
	}

	@Definition(
		id = "foodLevel",
		field = "Lnet/minecraft/world/food/FoodData;foodLevel:I")
	@Expression("this.foodLevel >= ?")
	@ModifyExpressionValue(method = "tick", at = @At("MIXINEXTRAS:EXPRESSION"))
	private boolean fd$ignoreFoodLevelWhenNourished(boolean original, Player player) {
		return original || player.hasEffect(ModEffects.NOURISHMENT);
	}

	@Inject(
		method = "tick",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/world/level/GameRules;RULE_NATURAL_REGENERATION:Lnet/minecraft/world/level/GameRules$Key;",
			opcode = Opcodes.GETSTATIC))
	private void fd$decreaseForced(Player player, CallbackInfo ci) {
		if (player.hasEffect(ModEffects.NOURISHMENT)) {
			if (this.fd$forcedExhaustionLevel > 4.0F)
				this.fd$forcedExhaustionLevel -= 4.0F;
		} else {
			this.fd$forcedExhaustionLevel = 0;
		}
	}

	@Inject(
		method = "readAdditionalSaveData",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/nbt/CompoundTag;contains(Ljava/lang/String;I)Z",
			shift = Shift.AFTER))
	private void fd$readAdditional(CompoundTag tag, CallbackInfo ci) {
		this.fd$forcedExhaustionLevel = tag.getFloat("farmersdelight:forcedExhaustionLevel");
	}

	@Inject(method = "addAdditionalSaveData", at = @At("HEAD"))
	private void fd$addAdditional(CompoundTag tag, CallbackInfo ci) {
		tag.putFloat("farmersdelight:forcedExhaustionLevel", this.fd$forcedExhaustionLevel);
	}

	@Override
	public void fd$addForcedExhaustion(float forcedExhaustion) {
		this.fd$forcedExhaustionLevel = Math.min(this.fd$forcedExhaustionLevel + forcedExhaustion, 40.0F);
	}

	@Override
	public void fd$setForcedExhaustion(float forcedExhaustion) {
		this.fd$forcedExhaustionLevel = forcedExhaustion;
	}

	@Override
	public float fd$getForcedExhaustionLevel() {
		return this.fd$forcedExhaustionLevel;
	}
}
