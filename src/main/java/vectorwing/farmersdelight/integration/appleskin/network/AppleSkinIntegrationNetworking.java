package vectorwing.farmersdelight.integration.appleskin.network;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class AppleSkinIntegrationNetworking
{
	public static void registerPayloadHandlers(PayloadRegistrar registrar) {
		registrar.playToClient(ForcedExhaustionSyncPayload.TYPE, ForcedExhaustionSyncPayload.STREAM_CODEC, ForcedExhaustionSyncPayload::handle);
	}
}
