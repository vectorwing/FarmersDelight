package vectorwing.farmersdelight.integration.appleskin.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import vectorwing.farmersdelight.FarmersDelight;

public record ForcedExhaustionSyncPayload(float forcedExhaustionLevel) implements CustomPacketPayload
{
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(FarmersDelight.MODID, "forced_exhaustion_sync");
	public static final Type<ForcedExhaustionSyncPayload> TYPE = new Type<>(ID);
	public static final StreamCodec<RegistryFriendlyByteBuf, ForcedExhaustionSyncPayload> STREAM_CODEC = StreamCodec.composite(
		ByteBufCodecs.FLOAT,
		ForcedExhaustionSyncPayload::forcedExhaustionLevel,
		ForcedExhaustionSyncPayload::new
	);

	@Override
	public Type<? extends CustomPacketPayload> type()
	{
		return TYPE;
	}

	public static void handle(final ForcedExhaustionSyncPayload message, final IPayloadContext ctx)
	{
		ctx.enqueueWork(() -> {
			ctx.player().getFoodData().fd$setForcedExhaustion(message.forcedExhaustionLevel());
		});
	}
}