package cookiedookie.spawnier.item;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SpawnierItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Spawnier.MOD_ID);
    public static final DeferredItem<Item> EGGSHELL = ITEMS.registerSimpleItem("eggshell", properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final DeferredItem<Item> BLUE_EGGSHELL = ITEMS.registerSimpleItem("blue_eggshell", properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final DeferredItem<Item> BROWN_EGGSHELL = ITEMS.registerSimpleItem("brown_eggshell", properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final DeferredItem<Item> MOURNING_SHELL = ITEMS.registerSimpleItem("mourning_shell", properties -> properties.stacksTo(16).rarity(Rarity.UNCOMMON));
}