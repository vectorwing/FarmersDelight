package vectorwing.farmersdelight.common.utility;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import vectorwing.farmersdelight.common.block.MushroomColonyBlock;
import vectorwing.farmersdelight.common.mixin.accessor.CropBlockAccessor;

public class BlockUtils
{
	public static boolean isValidType(Level level, BlockPos pos, BlockState state) {
		if (state.getBlock() instanceof CropBlock) {
			return true;
		}

		if (state.is(BlockTags.CROPS)) {
			return true;
		}

		if (state.getCollisionShape(level, pos).isEmpty()) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty))
					continue;
				if (!property.getName().equals(BlockStateProperties.AGE_1.getName()))
					continue;
				if (property.equals(BlockStateProperties.AGE_25) || property.equals(BlockStateProperties.AGE_15))
					continue;
				return true;
			}
		}

		return false;
	}

	public static boolean isHarvestable(Level level, BlockPos pos, BlockState state) {
		if (state.getBlock() instanceof CropBlock crop) {
			return crop.isMaxAge(state);
		}

		// TODO: This seems like the perfect case for the datamap!
		if (state.getBlock() instanceof SweetBerryBushBlock && state.getValue(SweetBerryBushBlock.AGE) > 1) {
			return true;
		}

		if (state.is(BlockTags.CROPS) || state.getBlock() instanceof CocoaBlock) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty ageProperty))
					continue;
				if (!property.getName().equals(BlockStateProperties.AGE_1.getName()))
					continue;
				int age = state.getValue(ageProperty);
				if (state.getBlock() instanceof SweetBerryBushBlock && age <= 1)
					continue;
				if (age == 0 || (ageProperty.getPossibleValues().size() - 1 != age))
					continue;
				return true;
			}
		}

		return false;
	}

	public static BlockState getHarvestedCropState(Level level, BlockPos pos, BlockState state) {
		Block block = state.getBlock();
		if (block instanceof CropBlock crop) {
			BlockState newState = crop.getStateForAge(0);
			if (!newState.is(block))
				return newState;
			IntegerProperty ageProperty = ((CropBlockAccessor) crop).fd$getAgeProperty();
			return state.setValue(ageProperty, 0);
		}
		if (block instanceof SweetBerryBushBlock) {
			return state.setValue(SweetBerryBushBlock.AGE, 1);
		}
		if (state.getCollisionShape(level, pos)
			.isEmpty() || block instanceof CocoaBlock) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty ageProperty))
					continue;
				if (!property.getName()
					.equals(BlockStateProperties.AGE_1.getName()))
					continue;
				return state.setValue(ageProperty, 0);
			}
		}

		if (state.getFluidState()
			.isEmpty())
			return Blocks.AIR.defaultBlockState();
		return state.getFluidState()
			.createLegacyBlock();
	}

	public static ItemStack getReplantItem(BlockState state) {
		Block block = state.getBlock();
		if (block instanceof SweetBerryBushBlock || block instanceof CaveVines) {
			return ItemStack.EMPTY;
		} else if (block instanceof MushroomColonyBlock colony) {
			return colony.mushroomType.value().getDefaultInstance();
		}
		return new ItemStack(block);
	}
}
