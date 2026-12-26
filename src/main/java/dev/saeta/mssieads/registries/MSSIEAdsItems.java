package dev.saeta.mssieads.registries;

import dev.saeta.mssieads.MSSIEAdditions;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MSSIEAdsItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MSSIEAdditions.MOD_ID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
