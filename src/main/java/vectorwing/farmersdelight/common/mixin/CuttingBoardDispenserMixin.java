package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.common.block.entity.dispenser.CuttingBoardDispenseBehavior;

@Mixin(DispenserBlock.class)
public abstract class CuttingBoardDispenserMixin
{
	@Inject(
		method = "dispenseFrom",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/DispenserBlock;getDispenseMethod(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/core/dispenser/DispenseItemBehavior;"),
		cancellable = true)
	public void fd$dispenseCuttingBoard(ServerLevel level, BlockState state, BlockPos pos, CallbackInfo ci,
										@Local BlockSource source, @Local ItemStack stack) {
		if (CuttingBoardDispenseBehavior.dispense(source, stack)) ci.cancel();
	}
}
