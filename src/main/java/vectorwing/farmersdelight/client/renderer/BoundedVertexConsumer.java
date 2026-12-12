package vectorwing.farmersdelight.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.phys.AABB;

public class BoundedVertexConsumer implements VertexConsumer {
	private final VertexConsumer wrapped;
	private final AABB bounds;

	public BoundedVertexConsumer(VertexConsumer wrapped, AABB bounds) {
		this.wrapped = wrapped;
		this.bounds = bounds;
	}

	@Override
	public void putBulkData(
		PoseStack.Pose pose,
		BakedQuad quad,
		float[] brightness,
		float red,
		float green,
		float blue,
		float alpha,
		int[] lightmap,
		int packedOverlay,
		boolean readAlpha
	) {
		var vertices = quad.getVertices();
		for (int i = 0; i < 4; i++) {
			// ModelBlockRenderer#calculateShape
			float x = Float.intBitsToFloat(vertices[i * 8]);
			float y = Float.intBitsToFloat(vertices[i * 8 + 1]);
			float z = Float.intBitsToFloat(vertices[i * 8 + 2]);

			if (x < bounds.minX || x > bounds.maxX || y < bounds.minY || y > bounds.maxY || z < bounds.minZ || z > bounds.maxZ)
				return;
		}
		wrapped.putBulkData(pose, quad, brightness, red, green, blue, alpha, lightmap, packedOverlay, readAlpha);
	}

	@Override
	public VertexConsumer addVertex(float x, float y, float z) {
		wrapped.addVertex(x, y, z);
		return this;
	}

	@Override
	public VertexConsumer setColor(int red, int green, int blue, int alpha) {
		wrapped.setColor(red, green, blue, alpha);
		return this;
	}

	@Override
	public VertexConsumer setUv(float u, float v) {
		wrapped.setUv(u, v);
		return this;
	}

	@Override
	public VertexConsumer setUv1(int u, int v) {
		wrapped.setUv1(u, v);
		return this;
	}

	@Override
	public VertexConsumer setUv2(int u, int v) {
		wrapped.setUv2(u, v);
		return this;
	}

	@Override
	public VertexConsumer setNormal(float normalX, float normalY, float normalZ) {
		wrapped.addVertex(normalX, normalY, normalZ);
		return this;
	}
}
