package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.common.block.AbstractStoveBlock;

@Mixin(ThrownPotion.class)
public abstract class ThrownPotionMixin extends ThrowableItemProjectile
{
	public ThrownPotionMixin(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(method = "dowseFire", at = @At("TAIL"))
	private void fd$extinguishStove(BlockPos pos, CallbackInfo ci, @Local BlockState state) {
		if (state.getBlock() instanceof AbstractStoveBlock stove && AbstractStoveBlock.isLitStove(state)) {
			this.level().levelEvent(null, LevelEvent.SOUND_EXTINGUISH_FIRE, pos, 0);
			stove.updateBlock(this.getOwner(), this.level(), pos);
			this.level().setBlockAndUpdate(pos, state.setValue(AbstractStoveBlock.LIT, false));
		}
	}
}