package dev.saeta.mssieads;

import dev.saeta.mssieads.networking.MSSIEAdsC2SPackets;
import dev.saeta.mssieads.registries.*;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(MSSIEAdditions.MOD_ID)
public class MSSIEAdditions {
    public static final String MOD_ID = "mssieads";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MSSIEAdditions(IEventBus modEventBus, ModContainer modContainer) {

        MSSIEAdsBlocks.register(modEventBus);
        MSSIEAdsItems.register(modEventBus);
        MSSIEAdsBlockEntities.register(modEventBus);
        MSSIEAdsCreativeModeTabs.register(modEventBus);
        MSSIEAdsMenuTypes.register(modEventBus);

        modEventBus.addListener(MSSIEAdsC2SPackets::register);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ResourceLocation locate(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }


}
