package com.notbraker.vanillaplusextravaganda.client;

import com.notbraker.vanillaplusextravaganda.VanillaPlusExtravaganda;
import com.notbraker.vanillaplusextravaganda.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

@SuppressWarnings("null")
@Mod.EventBusSubscriber(modid = VanillaPlusExtravaganda.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    private ClientSetup() {
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Objects.requireNonNull(ModEntities.GRAPPLING_HOOK.get()), GrapplingHookArrowRenderer::new);
    }

    private static final class GrapplingHookArrowRenderer extends ArrowRenderer<com.notbraker.vanillaplusextravaganda.entity.GrapplingHookEntity> {
        private static final ResourceLocation ARROW_TEXTURE =
                ResourceLocation.fromNamespaceAndPath("minecraft", "textures/entity/projectiles/arrow.png");

        private GrapplingHookArrowRenderer(EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public @NotNull ResourceLocation getTextureLocation(
                @NotNull com.notbraker.vanillaplusextravaganda.entity.GrapplingHookEntity entity
        ) {
            return ARROW_TEXTURE;
        }
    }
}

