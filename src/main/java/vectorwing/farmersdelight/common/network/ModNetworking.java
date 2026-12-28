package vectorwing.farmersdelight.common.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.network.payload.FlipSkilletPayload;
import vectorwing.farmersdelight.common.network.payload.RichSoilBoostParticlesPayload;
import vectorwing.farmersdelight.integration.appleskin.event.ForcedExhaustionSyncEvents;
import vectorwing.farmersdelight.integration.appleskin.network.AppleSkinIntegrationNetworking;

@EventBusSubscriber(modid = FarmersDelight.MODID)
public class ModNetworking
{
	@SubscribeEvent
	public static void registerPayloadHandlers(RegisterPayloadHandlersEvent event) {
		final PayloadRegistrar registrar = event.registrar("1");

		registrar.playToClient(RichSoilBoostParticlesPayload.TYPE, RichSoilBoostParticlesPayload.STREAM_CODEC, RichSoilBoostParticlesPayload::handle);
        registrar.playToServer(FlipSkilletPayload.TYPE, FlipSkilletPayload.STREAM_CODEC, FlipSkilletPayload::handle);

		if (ModList.get().isLoaded("appleskin")) {
			AppleSkinIntegrationNetworking.registerPayloadHandlers(registrar);
			NeoForge.EVENT_BUS.register(new ForcedExhaustionSyncEvents());
		}
	}
}
