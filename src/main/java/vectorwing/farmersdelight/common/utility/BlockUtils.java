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
import vectorwing.farmersdelight.common.block.HangingTomatoBlock;
import vectorwing.farmersdelight.common.block.MushroomColonyBlock;
import vectorwing.farmersdelight.common.block.RiceBlock;
import vectorwing.farmersdelight.common.mixin.accessor.CropBlockAccessor;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModDataMaps;

public class BlockUtils
{
	public static boolean isValidType(Level level, BlockPos pos, BlockState state) {

		Block block = state.getBlock();
		if (block instanceof CropBlock)
			return true;
		if (block instanceof SweetBerryBushBlock)
			return true;
		if (block instanceof CaveVines)
			return true;
		if (block.builtInRegistryHolder().getData(ModDataMaps.MUSHROOM_COLONIES) != null)
			return isOnRichSoil(level, pos);
		if (block instanceof MushroomColonyBlock)
			return true;
		if (block instanceof RiceBlock)
			return true;

		if (block instanceof CocoaBlock || state.is(BlockTags.CROPS)) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty))
					continue;
				if (!property.getName().equals(agePropertyName()))
					continue;
				if (property.equals(BlockStateProperties.AGE_25) || property.equals(BlockStateProperties.AGE_15))
					continue;
				return true;
			}
		}

		return false;
	}

	public static boolean isHarvestable(Level level, BlockPos pos, BlockState state) {

		Block block = state.getBlock();
		if (block instanceof CropBlock crop)
			return crop.isMaxAge(state);
		// TODO: This seems like the perfect case for the datamap!
		if (block instanceof SweetBerryBushBlock)
			return state.getValue(SweetBerryBushBlock.AGE) > 1;
		if (block instanceof CaveVines)
			return CaveVines.hasGlowBerries(state);
		if (block.builtInRegistryHolder().getData(ModDataMaps.MUSHROOM_COLONIES) != null)
			return false;
		if (block instanceof MushroomColonyBlock colony)
			return state.getValue(colony.getAgeProperty()) > 0;

		if (state.is(BlockTags.CROPS) || state.getBlock() instanceof CocoaBlock) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty ageProperty))
					continue;
				if (!property.getName().equals(agePropertyName()))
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

	public static BlockState getReplantedState(Level level, BlockPos pos, BlockState state) {

		Block block = state.getBlock();
		if (block instanceof CropBlock crop) {
			BlockState newState = crop.getStateForAge(0);
			if (!newState.is(block))
				return newState;
			IntegerProperty ageProperty = ((CropBlockAccessor) crop).fd$getAgeProperty();
			return state.setValue(ageProperty, 0);
		}

		if (block instanceof SweetBerryBushBlock)
			return state.setValue(SweetBerryBushBlock.AGE, 1);
		if (block instanceof CaveVines)
			return state.setValue(CaveVines.BERRIES, false);
		if (block instanceof MushroomColonyBlock colony)
			return state.setValue(colony.getAgeProperty(), 0);

		if (block instanceof CocoaBlock || state.is(BlockTags.CROPS)) {
			for (Property<?> property : state.getProperties()) {
				if (!(property instanceof IntegerProperty ageProperty))
					continue;
				if (!property.getName().equals(agePropertyName()))
					continue;
				return state.setValue(ageProperty, 0);
			}
		}

		if (state.getFluidState().isEmpty())
			return Blocks.AIR.defaultBlockState();
		return state.getFluidState().createLegacyBlock();
	}

	// Empty = nothing required, the stack returned here should get smaller when going through the drop list to fulfill the item requirement until it's emptied.
	public static ItemStack getReplantItem(BlockState state) {
		Block block = state.getBlock();
		if (block instanceof SweetBerryBushBlock || block instanceof CaveVines || block instanceof HangingTomatoBlock) {
			return ItemStack.EMPTY;
		} else if (block instanceof MushroomColonyBlock colony) {
			return new ItemStack(colony.mushroomType.value(), 2);
		}
		return new ItemStack(block);
	}

	// Made this a util method because Create checks it too, thought it'd be nice if it can also use this one someday.
	public static boolean isOnRichSoil(Level level, BlockPos pos) {
		return level.getBlockState(pos.below()).is(ModBlocks.RICH_SOIL.get());
	}

	public static String agePropertyName() {
		return BlockStateProperties.AGE_1.getName();
	}
}
