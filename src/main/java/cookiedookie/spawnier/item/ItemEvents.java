package cookiedookie.spawnier.item;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = Spawnier.MOD_ID)
public class ItemEvents {
    private static final CreativeModeTab.TabVisibility DEFAULT_TAB_VISIBILITY = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;

    @SubscribeEvent
    private static void buildTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            ItemStack blue_egg = Items.BLUE_EGG.getDefaultInstance();
            event.insertAfter(blue_egg, SpawnierItems.BLUE_EGGSHELL.toStack(), DEFAULT_TAB_VISIBILITY);
            event.insertAfter(blue_egg, SpawnierItems.BROWN_EGGSHELL.toStack(), DEFAULT_TAB_VISIBILITY);
            event.insertAfter(blue_egg, SpawnierItems.EGGSHELL.toStack(), DEFAULT_TAB_VISIBILITY);
        }

        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.insertBefore(
                    Items.CHICKEN_SPAWN_EGG.getDefaultInstance(),
                    SpawnierItems.MOURNING_SHELL.toStack(),
                    DEFAULT_TAB_VISIBILITY
            );
        }

        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.insertAfter(
                    Items.LEAD.getDefaultInstance(),
                    SpawnierItems.MOURNING_SHELL.toStack(),
                    DEFAULT_TAB_VISIBILITY
            );
        }
    }

    @SubscribeEvent
    private static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity target = event.getEntity();

        if (target.level().isClientSide() || target instanceof EnderDragon) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) return;

        InteractionHand handWithShell = null;
        for (InteractionHand hand : InteractionHand.values()) {
            if (attacker.getItemInHand(hand).is(SpawnierItems.MOURNING_SHELL)) {
                handWithShell = hand;
                break;
            }
        }
        if (handWithShell == null) return;

        event.setCanceled(MourningShell.absorbEntityOnDeath(target, attacker, handWithShell));
    }
}