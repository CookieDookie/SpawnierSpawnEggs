package cookiedookie.spawnier.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Function;

public class SpawnierItems {
    public static final Item EGGSHELL = register(SpawnierItemIds.EGGSHELL, Item::new, new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Item BLUE_EGGSHELL = register(SpawnierItemIds.BLUE_EGGSHELL, Item::new, new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Item BROWN_EGGSHELL = register(SpawnierItemIds.BROWN_EGGSHELL, Item::new, new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Item MOURNING_SHELL = register(SpawnierItemIds.MOURNING_SHELL, Item::new, new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));

    private static Item register(ResourceKey<Item> id, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
        return Registry.register(BuiltInRegistries.ITEM, id, itemFactory.apply(properties.setId(id)));
    }

    public static void initialize() {
        MourningShell.initialize();
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(creativeTab -> creativeTab.insertAfter(Items.BLUE_EGG, EGGSHELL, BROWN_EGGSHELL, BLUE_EGGSHELL));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(creativeTab -> creativeTab.insertBefore(Items.CHICKEN_SPAWN_EGG, MOURNING_SHELL));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(creativeTab -> creativeTab.insertAfter(Items.LEAD, MOURNING_SHELL));
    }
}