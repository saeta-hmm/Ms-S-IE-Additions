package dev.saeta.mssieads.networking;

import dev.saeta.mssieads.networking.payloads.ImprovedWorkbenchCraftPayload;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class MSSIEAdsC2SPackets {

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(ImprovedWorkbenchCraftPayload.TYPE, ImprovedWorkbenchCraftPayload.CODEC, ImprovedWorkbenchCraftPayload.getPayloadHandler());

    }

}
