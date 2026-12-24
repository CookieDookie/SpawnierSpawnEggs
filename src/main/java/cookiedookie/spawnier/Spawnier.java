package cookiedookie.spawnier;

import cookiedookie.spawnier.component.SpawnierDataComponents;
import cookiedookie.spawnier.entity.SpawnierEntityTypes;
import cookiedookie.spawnier.item.SpawnierItems;
import cookiedookie.spawnier.sound.SpawnierSoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(Spawnier.MOD_ID)
public class Spawnier {
    public static final String MOD_ID = "spawnier";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public Spawnier(IEventBus modEventBus) {
        SpawnierDataComponents.DATA_COMPONENTS.register(modEventBus);
        SpawnierEntityTypes.ENTITY_TYPES.register(modEventBus);
        SpawnierItems.ITEMS.register(modEventBus);
        SpawnierSoundEvents.SOUND_EVENTS.register(modEventBus);
    }
}