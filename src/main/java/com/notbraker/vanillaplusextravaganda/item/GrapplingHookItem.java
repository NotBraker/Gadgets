package com.notbraker.vanillaplusextravaganda.item;

import com.notbraker.vanillaplusextravaganda.entity.GrapplingHookEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("null")
public class GrapplingHookItem extends Item {
    private static final int COOLDOWN_TICKS = 20;
    private static final float LAUNCH_SPEED = 3.25F;
    private static final float INACCURACY = 0.0F;

    public GrapplingHookItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(
            @NotNull Level level,
            @NotNull Player player,
            @NotNull InteractionHand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            GrapplingHookEntity grapplingHookEntity = new GrapplingHookEntity(level, player);
            grapplingHookEntity.shootFromRotation(
                    player,
                    player.getXRot(),
                    player.getYRot(),
                    0.0F,
                    LAUNCH_SPEED,
                    INACCURACY
            );
            level.addFreshEntity(grapplingHookEntity);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F);
        }

        player.getCooldowns().addCooldown(this, COOLDOWN_TICKS);
        stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}

