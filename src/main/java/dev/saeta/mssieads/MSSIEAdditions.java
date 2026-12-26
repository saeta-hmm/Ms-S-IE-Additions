package dev.saeta.mssieads;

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

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

}
