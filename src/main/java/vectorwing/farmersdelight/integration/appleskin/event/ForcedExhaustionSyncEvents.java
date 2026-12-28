package vectorwing.farmersdelight.integration.appleskin.event;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import vectorwing.farmersdelight.common.registry.ModEffects;
import vectorwing.farmersdelight.integration.appleskin.network.ForcedExhaustionSyncPayload;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// https://github.com/squeek502/AppleSkin/blob/cd80d147c7a326ce67731f9ef546a65d72c98629/java/squeek/appleskin/network/SyncHandler.java
// Technically can still register this and sync the value if AppleSkin is not present, just not very meaningful to.
public class ForcedExhaustionSyncEvents
{
	private static final Map<UUID, Float> lastForcedExhaustionLevels = new HashMap<>();

	@SubscribeEvent
	public void onLivingTickEvent(EntityTickEvent.Pre event) {
		if (!(event.getEntity() instanceof ServerPlayer player) || !player.hasEffect(ModEffects.NOURISHMENT))
			return;

		Float lastForcedExhaustionLevel = lastForcedExhaustionLevels.get(player.getUUID());

		float forcedExhaustionLevel = player.getFoodData().fd$getForcedExhaustionLevel();
		if (lastForcedExhaustionLevel == null || Math.abs(lastForcedExhaustionLevel - forcedExhaustionLevel) >= 0.01f) {
			var payload = new ForcedExhaustionSyncPayload(forcedExhaustionLevel);
			sendOptionalPayloadToPlayer(player, payload);
			lastForcedExhaustionLevels.put(player.getUUID(), forcedExhaustionLevel);
		}
	}

	private static void sendOptionalPayloadToPlayer(ServerPlayer player, CustomPacketPayload payload) {
		if (!player.connection.hasChannel(payload.type().id())) return;
		PacketDistributor.sendToPlayer(player, payload);
	}

	@SubscribeEvent
	public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer))
			return;

		lastForcedExhaustionLevels.remove(event.getEntity().getUUID());
	}
}
