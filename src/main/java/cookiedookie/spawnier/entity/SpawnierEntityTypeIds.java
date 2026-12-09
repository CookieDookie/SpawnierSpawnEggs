package cookiedookie.spawnier.entity;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class SpawnierEntityTypeIds {
    public static final ResourceKey<EntityType<?>> SPAWN_EGG = ResourceKey.create(
            Registries.ENTITY_TYPE, Spawnier.id("spawn_egg")
    );
}