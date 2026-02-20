package com.notbraker.vanillaplusextravaganda.registry;

import com.notbraker.vanillaplusextravaganda.VanillaPlusExtravaganda;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, VanillaPlusExtravaganda.MOD_ID);
    // Add new blocks here with BLOCKS.register("your_block", () -> new Block(...)).
    // Pair each block with an item by calling ModItems.registerBlockItem("your_block", YOUR_BLOCK::get).

    private ModBlocks() {
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

