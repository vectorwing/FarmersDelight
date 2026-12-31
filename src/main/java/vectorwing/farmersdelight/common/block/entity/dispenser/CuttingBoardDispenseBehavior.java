package vectorwing.farmersdelight.common.block.entity.dispenser;

import com.mojang.logging.annotations.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.LevelEvent;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;

import javax.annotation.ParametersAreNonnullByDefault;

/**
 * Uses the given item as a tool when facing a Cutting Board.
 */
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class CuttingBoardDispenseBehavior
{
	public static boolean dispense(BlockSource source, ItemStack stack) {
		if (!Configuration.ENABLE_DISPENSER_TOOLS_CUTTING_BOARD.get())
			return false;

		Level level = source.level();
		Direction facing = source.state().getValue(DispenserBlock.FACING);
		BlockPos sourcePos = source.pos();
		BlockPos pos = sourcePos.relative(facing);

		if (!(level.getBlockState(pos).getBlock() instanceof CuttingBoardBlock
			&& level.getBlockEntity(pos) instanceof CuttingBoardBlockEntity cuttingBoard))
			return false;

		boolean result = !cuttingBoard.isEmpty() && cuttingBoard.processStoredItemUsingTool(stack, null);
		level.levelEvent(result ? LevelEvent.SOUND_DISPENSER_DISPENSE : LevelEvent.SOUND_DISPENSER_FAIL, sourcePos, 0);
		level.levelEvent(LevelEvent.PARTICLES_SHOOT_SMOKE, sourcePos, facing.get3DDataValue());

		return true;
	}
}
