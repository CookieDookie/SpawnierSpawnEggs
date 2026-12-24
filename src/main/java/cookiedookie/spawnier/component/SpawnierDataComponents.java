package cookiedookie.spawnier.component;

import com.mojang.serialization.Codec;
import cookiedookie.spawnier.Spawnier;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SpawnierDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Spawnier.MOD_ID);
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Boolean>> WAS_MOURNING_SHELL =
            DATA_COMPONENTS.registerComponentType(
                    "was_mourning_shell",
                    builder -> builder
                            .persistent(Codec.BOOL)
                            .networkSynchronized(ByteBufCodecs.BOOL)
            );
}