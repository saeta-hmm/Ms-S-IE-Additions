package dev.saeta.mssieads.registries;

import dev.saeta.mssieads.MSSIEAdditions;
import dev.saeta.mssieads.blocks.workbench.ImprovedWorkbenchBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class MSSIEAdsBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MSSIEAdditions.MOD_ID);

    public static final DeferredBlock<ImprovedWorkbenchBlock> IMPROVED_WORKBENCH = registerBlock("improved_workbench",
            () -> new ImprovedWorkbenchBlock(BlockBehaviour.Properties.of()
                    .sound(SoundType.WOOD)
                    .strength(1F, 0.8f)
                    .forceSolidOn()
            )
    );

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        MSSIEAdsItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> blockSupplier, Function<DeferredBlock<T>, ? extends Item> itemFactory) {
        DeferredBlock<T> block = BLOCKS.register(name, blockSupplier);
        MSSIEAdsItems.ITEMS.register(name, () -> itemFactory.apply(block));
        return block;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

}
