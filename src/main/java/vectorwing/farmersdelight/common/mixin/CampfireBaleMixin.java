package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.tag.ModTags;

@Mixin(CampfireBlock.class)
public abstract class CampfireBaleMixin
{
	@ModifyReturnValue(method = "isSmokeSource", at = @At("TAIL"))
	public boolean fd$isSmokeSource(boolean original, BlockState state) {
		return original || state.is(ModTags.Blocks.CAMPFIRE_SIGNAL_SMOKE);
	}
}