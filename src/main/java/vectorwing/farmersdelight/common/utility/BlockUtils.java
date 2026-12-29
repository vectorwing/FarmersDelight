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
	/**
	 * Checks if the target block is eligible to be brought to the harvesting event phase (i.e. potentially harvestable) and have the regular block breaking process denied fully.
	 */
	public static boolean isHarvestTarget(Level level, BlockPos pos, BlockState state) {

		if (preservedFromHarvest(level, pos, state))
			return true;

		Block block = state.getBlock();
		if (block instanceof CropBlock)
			return true;
		if (block instanceof SweetBerryBushBlock)
			return true;
		if (block instanceof CaveVines)
			return true;
		if (block instanceof MushroomColonyBlock)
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

	/**
	 * Checks if the target block can be actually harvested, which should be mostly based on maturity (age, fruit status, etc.).
	 */
	public static boolean readyForHarvest(Level level, BlockPos pos, BlockState state) {

		if (preservedFromHarvest(level, pos, state))
			return false;

		Block block = state.getBlock();
		if (block instanceof CropBlock crop)
			return crop.isMaxAge(state);
		// TODO: This seems like the perfect case for the datamap!
		if (block instanceof SweetBerryBushBlock)
			return state.getValue(SweetBerryBushBlock.AGE) > 1;
		if (block instanceof CaveVines)
			return CaveVines.hasGlowBerries(state);
		if (block instanceof MushroomColonyBlock colony)
			return state.getValue(colony.getAgeProperty()) > 0;

		if (block instanceof CocoaBlock || state.is(BlockTags.CROPS)) {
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

	// Oh hey is this redundant? Just thought it'd be easier to read and make exceptions.
	/**
	 * Indicates the target block should not be broken in normal breaking process while also not able to be harvested.
	 */
	public static boolean preservedFromHarvest(Level level, BlockPos pos, BlockState state) {
		Block block = state.getBlock();
		if (block instanceof StemBlock || block instanceof AttachedStemBlock)
			return true;
		if (block.builtInRegistryHolder().getData(ModDataMaps.MUSHROOM_COLONIES) != null)
			return true;
		if (block instanceof RiceBlock)
			return true;

		return false;
	}

	/**
	 * Returns the replacement block state after getting harvested and replanted.
	 */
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

	/**
	 * Gets the item stack required to replant. The replanting will only trigger when the requirement is fulfilled from the drop list and will then be subtracted from it.
	 * @param state The replanted block state.
	 * @return The required item stack.
	 */
	public static ItemStack getReplantItem(BlockState state) {
		Block block = state.getBlock();
		if (block instanceof SweetBerryBushBlock || block instanceof CaveVines || block instanceof HangingTomatoBlock) {
			return ItemStack.EMPTY;
		} else if (block instanceof MushroomColonyBlock colony) {
			return new ItemStack(colony.mushroomType.value(), 2);
		}
		return new ItemStack(block);
	}

	public static boolean isOnRichSoil(Level level, BlockPos pos) {
		return level.getBlockState(pos.below()).is(ModBlocks.RICH_SOIL.get());
	}

	public static String agePropertyName() {
		return BlockStateProperties.AGE_1.getName();
	}
}
