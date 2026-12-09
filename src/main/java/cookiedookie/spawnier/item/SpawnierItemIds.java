package cookiedookie.spawnier.item;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class SpawnierItemIds {
    public static final ResourceKey<Item> EGGSHELL = create("eggshell");
    public static final ResourceKey<Item> BLUE_EGGSHELL = create("blue_eggshell");
    public static final ResourceKey<Item> BROWN_EGGSHELL = create("brown_eggshell");
    public static final ResourceKey<Item> MOURNING_SHELL = create("mourning_shell");

    private static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Spawnier.id(name));
    }
}