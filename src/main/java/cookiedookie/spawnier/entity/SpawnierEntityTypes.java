package cookiedookie.spawnier.entity;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SpawnierEntityTypes {
    public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(Spawnier.MOD_ID);
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownSpawnEgg>> SPAWN_EGG = ENTITY_TYPES.registerEntityType(
            "spawn_egg", ThrownSpawnEgg::new, MobCategory.MISC,
            builder -> builder
                    .noLootTable()
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
    );
}