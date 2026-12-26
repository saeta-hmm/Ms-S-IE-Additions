package dev.saeta.mssieads.registries;

import dev.saeta.mssieads.MSSIEAdditions;
import dev.saeta.mssieads.blocks.workbench.ImprovedWorkbenchBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MSSIEAdsBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MSSIEAdditions.MOD_ID);

    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<ImprovedWorkbenchBlockEntity>> IMPROVED_WORKBENCH = BLOCK_ENTITIES.register(
            "improved_workbench", () -> BlockEntityType.Builder.of(ImprovedWorkbenchBlockEntity::new, MSSIEAdsBlocks.IMPROVED_WORKBENCH.get()).build(null)
    );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }

}
