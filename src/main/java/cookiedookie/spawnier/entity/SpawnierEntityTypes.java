package cookiedookie.spawnier.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class SpawnierEntityTypes {
    public static final EntityType<ThrownSpawnEgg> SPAWN_EGG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            SpawnierEntityTypeIds.SPAWN_EGG,
            EntityType.Builder.<ThrownSpawnEgg>of(ThrownSpawnEgg::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(SpawnierEntityTypeIds.SPAWN_EGG)
    );

    public static void initialize() {}
}