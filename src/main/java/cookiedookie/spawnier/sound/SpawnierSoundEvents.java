package cookiedookie.spawnier.sound;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class SpawnierSoundEvents {
    public static final SoundEvent MOURNING_SHELL_ABSORB = register("item.mourning_shell.absorb");

    private static SoundEvent register(final String id) {
        Identifier identifier = Spawnier.id(id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void initialize() {}
}
