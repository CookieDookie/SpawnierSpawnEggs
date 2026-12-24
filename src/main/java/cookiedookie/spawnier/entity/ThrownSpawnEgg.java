package cookiedookie.spawnier.entity;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ThrownSpawnEgg extends ThrowableItemProjectile {
    private static final EntityDimensions ZERO_SIZED_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F);

    public ThrownSpawnEgg(EntityType<? extends ThrownSpawnEgg> type, Level level) {
        super(type, level);
    }

    public ThrownSpawnEgg(Level level, LivingEntity mob, ItemStack itemStack) {
        super(SpawnierEntityTypes.SPAWN_EGG.get(), mob, level, itemStack);
    }

    public ThrownSpawnEgg(Level level, double x, double y, double z, ItemStack itemStack) {
        super(SpawnierEntityTypes.SPAWN_EGG.get(), x, y, z, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.PIG_SPAWN_EGG;
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);

        if (!(this.level() instanceof ServerLevel level)) return;

        ItemStack itemStack = this.getItem();
        EntityType<?> type = TypedEntityData.getType(itemStack);

        if (type != null && type.canSpawn(level)) {
            LivingEntity owner = this.getOwner() instanceof LivingEntity livingOwner ? livingOwner : null;
            Entity entity = type.create(
                    level,
                    EntityType.createDefaultStackConfig(level, itemStack, owner),
                    this.blockPosition(),
                    EntitySpawnReason.SPAWN_ITEM_USE,
                    false,
                    false
            );

            if (entity != null) {
                entity.snapTo(this.position());
                if (!(entity instanceof EnderDragon)) {
                    entity.fudgePositionAfterSizeChange(ZERO_SIZED_DIMENSIONS);
                }

                level.addFreshEntityWithPassengers(entity);
                level.gameEvent(owner, GameEvent.ENTITY_PLACE, this.position());
                if (entity instanceof Mob mob) mob.playAmbientSound();
            }
        }

        level.broadcastEntityEvent(this, (byte) 3);
        this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if (this.level() instanceof ServerLevel level) {
            hitResult.getEntity().hurtServer(
                    level,
                    this.damageSources().thrown(this, this.getOwner()),
                    0.0F
            );
        }
    }

    @Override
    public void handleEntityEvent(@EntityEvent.Value byte id) {
        if (id != 3) return;

        ItemStack item = this.getItem();
        if (item.isEmpty()) return;

        ItemParticleOption breakParticle = new ItemParticleOption(
                ParticleTypes.ITEM,
                ItemStackTemplate.fromNonEmptyStack(item)
        );

        for (int i = 0; i < 8; i++) {
            this.level().addParticle(
                    breakParticle,
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    (this.random.nextFloat() - 0.5) * 0.08,
                    (this.random.nextFloat() - 0.5) * 0.08,
                    (this.random.nextFloat() - 0.5) * 0.08
            );
        }
    }
}