package cookiedookie.spawnier.sound;

import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SpawnierSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, Spawnier.MOD_ID);
    public static final DeferredHolder<SoundEvent, SoundEvent> MOURNING_SHELL_ABSORB =
            SOUND_EVENTS.register("item.mourning_shell.absorb", SoundEvent::createVariableRangeEvent);
}