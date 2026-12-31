package vectorwing.farmersdelight.common.block.entity.dispenser;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.world.item.Item;

import javax.annotation.ParametersAreNonnullByDefault;

/**
 * @deprecated No longer needed for tools for Cutting Board dispensing.
 * @see CuttingBoardDispenserHandler
 */
@Deprecated(forRemoval = true, since = "1.3.5")
@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class CuttingBoardDispenseBehavior extends OptionalDispenseItemBehavior {

	public static final CuttingBoardDispenseBehavior INSTANCE = new CuttingBoardDispenseBehavior();

	public static void registerBehaviour(Item item, CuttingBoardDispenseBehavior behavior) {}
}