package dev.saeta.mssieads.registries;

import dev.saeta.mssieads.MSSIEAdditions;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MSSIEAdsCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MSSIEAdditions.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MSSIEADS_TAB = CREATIVE_MODE_TAB.register("mssieads_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(MSSIEAdsBlocks.IMPROVED_WORKBENCH.get()))
                    .title(Component.translatable("itemGroup.mssieads"))
                    .displayItems(((itemDisplayParameters, output) -> {

                        output.accept(MSSIEAdsBlocks.IMPROVED_WORKBENCH);


                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
