package com.notbraker.vanillaplusextravaganda.entity;

import com.notbraker.vanillaplusextravaganda.registry.ModEntities;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

@SuppressWarnings("null")
public class GrapplingHookEntity extends AbstractArrow {
    private static final double STOP_DISTANCE = 1.5D;
    private static final double MIN_PULL_SPEED = 0.20D;
    private static final double MAX_PULL_SPEED = 1.20D;
    private static final int FALL_DESPAWN_GRACE_TICKS = 8;
    private static final double PULL_DAMPING = 0.65D;

    private Vec3 hookPoint = Vec3.ZERO;
    private boolean hooked;

    public GrapplingHookEntity(EntityType<? extends GrapplingHookEntity> entityType, Level level) {
        super(entityType, level);
        this.pickup = Pickup.DISALLOWED;
    }

    public GrapplingHookEntity(Level level, LivingEntity owner) {
        this(ModEntities.GRAPPLING_HOOK.get(), level);
        this.setOwner(owner);
        this.setPos(owner.getX(), owner.getEyeY() - 0.1D, owner.getZ());
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide) {
            return;
        }

        if (this.hooked) {
            this.pullOwner();
            return;
        }

        if (this.tickCount > FALL_DESPAWN_GRACE_TICKS && this.getDeltaMovement().y < 0.0D) {
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        super.onHitBlock(result);

        if (this.level().isClientSide || this.hooked) {
            return;
        }

        this.hooked = true;
        this.hookPoint = result.getLocation();
        this.setPos(this.hookPoint.x, this.hookPoint.y, this.hookPoint.z);
        this.setDeltaMovement(Vec3.ZERO);
        this.setNoGravity(true);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    private void pullOwner() {
        Entity owner = this.getOwner();
        if (!(owner instanceof Player player) || !player.isAlive()) {
            this.discard();
            return;
        }

        Vec3 playerCenter = player.position().add(0.0D, player.getBbHeight() * 0.5D, 0.0D);
        Vec3 toHook = this.hookPoint.subtract(playerCenter);
        double distance = toHook.length();

        if (distance <= STOP_DISTANCE) {
            this.discard();
            return;
        }

        Vec3 direction = toHook.normalize();
        double speed = Math.min(MAX_PULL_SPEED, Math.max(MIN_PULL_SPEED, distance * 0.2D));
        Vec3 pullDelta = direction.scale(speed);

        player.setDeltaMovement(player.getDeltaMovement().scale(PULL_DAMPING).add(pullDelta));
        player.fallDistance = 0.0F;
        player.hurtMarked = true;
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return ItemStack.EMPTY;
    }
}

