package com.notbraker.vanillaplusextravaganda.registry;

import com.notbraker.vanillaplusextravaganda.VanillaPlusExtravaganda;
import com.notbraker.vanillaplusextravaganda.item.GrapplingHookItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Objects;
import java.util.function.Supplier;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, VanillaPlusExtravaganda.MOD_ID);
    // Add new standalone items here with ITEMS.register("your_item", () -> new Item(new Item.Properties())).
    // TODO: add the item model file later at assets/vanillaplusextravaganda/models/item/grappling_hook.json.

    public static final RegistryObject<Item> GRAPPLING_HOOK = ITEMS.register(
            "grappling_hook",
            () -> new GrapplingHookItem(new Item.Properties().stacksTo(1).durability(250))
    );

    private ModItems() {
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    // Add a new block item later by registering the block in ModBlocks and calling this helper.
    public static RegistryObject<Item> registerBlockItem(String name, Supplier<? extends Block> blockSupplier) {
        return ITEMS.register(name, () -> new BlockItem(Objects.requireNonNull(blockSupplier.get()), new Item.Properties()));
    }
}

