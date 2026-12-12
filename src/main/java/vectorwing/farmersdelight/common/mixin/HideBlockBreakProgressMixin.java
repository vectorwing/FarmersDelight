package vectorwing.farmersdelight.common.mixin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import vectorwing.farmersdelight.client.renderer.BoundedVertexConsumer;
import vectorwing.farmersdelight.common.block.CanvasRugBlock;

@Mixin(BlockRenderDispatcher.class)
public abstract class HideBlockBreakProgressMixin
{
	@ModifyVariable(
		method = "renderBreakingTexture(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/BlockAndTintGetter;Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/neoforged/neoforge/client/model/data/ModelData;)V",
		at = @At("HEAD"),
		argsOnly = true)
	private VertexConsumer hideBlockDamage(VertexConsumer original, BlockState state) {
		if (state.getBlock() instanceof CanvasRugBlock)
			return new BoundedVertexConsumer(original, new AABB(BlockPos.ZERO));
		return original;
	}
}
