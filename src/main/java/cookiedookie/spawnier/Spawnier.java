package cookiedookie.spawnier;

import cookiedookie.spawnier.component.SpawnierDataComponents;
import cookiedookie.spawnier.entity.SpawnierEntityTypes;
import cookiedookie.spawnier.item.SpawnierItems;
import cookiedookie.spawnier.sound.SpawnierSoundEvents;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Spawnier implements ModInitializer {
	public static final String MOD_ID = "spawnier";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		SpawnierDataComponents.initialize();
		SpawnierEntityTypes.initialize();
		SpawnierItems.initialize();
		SpawnierSoundEvents.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}