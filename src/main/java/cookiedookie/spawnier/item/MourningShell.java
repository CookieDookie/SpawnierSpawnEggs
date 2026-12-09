package cookiedookie.spawnier.item;

import com.google.common.collect.ImmutableSet;
import cookiedookie.spawnier.Spawnier;
import cookiedookie.spawnier.component.SpawnierDataComponents;
import cookiedookie.spawnier.sound.SpawnierSoundEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class MourningShell {
    private static final ImmutableSet<String> EXCLUDED_TAGS = ImmutableSet.of(
            "UUID", "Pos", "Rotation", "Motion", "Passengers", "CustomName",
            "Health", "HurtTime", "DeathTime", "fall_distance", "leash",
            "last_hurt_by_player_memory_time", "last_hurt_by_player",
            "last_hurt_by_mob", "ticks_since_last_hurt_by_mob"
    );

    public static void initialize() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((target, damageSource, _) -> {
            if (target instanceof EnderDragon || !(damageSource.getEntity() instanceof LivingEntity attacker)) return true;

            InteractionHand handWithShell = null;
            for (InteractionHand hand : InteractionHand.values()) {
                if (attacker.getItemInHand(hand).is(SpawnierItems.MOURNING_SHELL)) {
                    handWithShell = hand;
                    break;
                }
            }
            if (handWithShell == null) return true;

            return !absorbEntityOnDeath(target, attacker, handWithShell);
        });
    }

    private static boolean absorbEntityOnDeath(LivingEntity target, LivingEntity attacker, InteractionHand hand) {
        ItemStack spawnEgg = getEntityAsSpawnEgg(target);
        if (spawnEgg == null) return false;

        ItemStack mourningShell = attacker.getItemInHand(hand);
        mourningShell.shrink(1);

        if (mourningShell.isEmpty()) {
            attacker.setItemInHand(hand, spawnEgg);
        } else if (!(attacker instanceof Player player && player.getInventory().add(spawnEgg))) {
            attacker.drop(spawnEgg, false, Prediction.PREDICTED);
        }

        if (target instanceof Leashable leashable) leashable.dropLeash();

        playSoundAndParticles(target);
        target.setHealth(0.01F);
        target.discard();

        return true;
    }

    private static @Nullable ItemStack getEntityAsSpawnEgg(Entity entity) {
        EntityType<?> entityType = entity.getType();
        Optional<Holder<Item>> spawnEggHolder = SpawnEggItem.byId(entityType);
        if (spawnEggHolder.isEmpty()) return null;

        ItemStack spawnEgg = new ItemStack(spawnEggHolder.get());
        spawnEgg.set(SpawnierDataComponents.WAS_MOURNING_SHELL, true);
        Optional.ofNullable(entity.getTyped(DataComponents.CUSTOM_NAME)).ifPresent(spawnEgg::set);

        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(
                entity.problemPath(), Spawnier.LOGGER
        )) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, entity.registryAccess());
            entity.saveWithoutId(output);
            for (String excludedTag : EXCLUDED_TAGS) output.discard(excludedTag);
            spawnEgg.set(DataComponents.ENTITY_DATA, TypedEntityData.of(entityType, output.buildResult()));
        }

        return spawnEgg;
    }

    private static void playSoundAndParticles(Entity entity) {
        if (!(entity.level() instanceof ServerLevel level)) return;

        AABB boundingBox = entity.getBoundingBox();
        Vec3 position = boundingBox.getCenter();
        double entitySize = boundingBox.getSize();

        level.playSound(
                null,
                position.x, position.y, position.z,
                SpawnierSoundEvents.MOURNING_SHELL_ABSORB,
                SoundSource.NEUTRAL,
                1.0F,
                level.getRandom().nextFloat() * 0.4F + 0.8F
        );

        level.sendParticles(
                ParticleTypes.POOF,
                position.x, position.y, position.z,
                (int) Math.round(entitySize * 20),
                0, 0, 0,
                entitySize / 8
        );
    }
}