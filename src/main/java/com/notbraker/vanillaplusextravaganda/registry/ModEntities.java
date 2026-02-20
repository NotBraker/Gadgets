package com.notbraker.vanillaplusextravaganda.registry;

import com.notbraker.vanillaplusextravaganda.VanillaPlusExtravaganda;
import com.notbraker.vanillaplusextravaganda.entity.GrapplingHookEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Objects;

@SuppressWarnings("null")
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, VanillaPlusExtravaganda.MOD_ID);
    // Add new mobs/projectiles here with ENTITY_TYPES.register("your_entity", () -> EntityType.Builder...build(...)).

    public static final RegistryObject<EntityType<GrapplingHookEntity>> GRAPPLING_HOOK = ENTITY_TYPES.register(
            "grappling_hook",
            () -> EntityType.Builder.<GrapplingHookEntity>of(GrapplingHookEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build(Objects.requireNonNull(ResourceLocation.fromNamespaceAndPath(
                            VanillaPlusExtravaganda.MOD_ID,
                            "grappling_hook"
                    )).toString())
    );

    private ModEntities() {
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}

