package cookiedookie.spawnier.component;

import com.mojang.serialization.Codec;
import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;

public class SpawnierDataComponents {
    public static final DataComponentType<Boolean> WAS_MOURNING_SHELL = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Spawnier.id("was_mourning_shell"),
            DataComponentType.<Boolean>builder()
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL)
                    .build()
    );

    public static void initialize() {}
}