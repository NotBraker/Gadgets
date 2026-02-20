package com.notbraker.vanillaplusextravaganda;

import com.notbraker.vanillaplusextravaganda.registry.ModBlocks;
import com.notbraker.vanillaplusextravaganda.registry.ModEntities;
import com.notbraker.vanillaplusextravaganda.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

@Mod(VanillaPlusExtravaganda.MOD_ID)
public class VanillaPlusExtravaganda {
    public static final String MOD_ID = "vanillaplusextravaganda";

    public VanillaPlusExtravaganda(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);

        modEventBus.addListener(this::addCreativeTabs);
    }

    private void addCreativeTabs(@NotNull BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(Objects.requireNonNull(ModItems.GRAPPLING_HOOK.get()));
        }
    }
}

