package cookiedookie.spawnier;

import cookiedookie.spawnier.entity.SpawnierEntityTypes;
import cookiedookie.spawnier.entity.ThrownSpawnEgg;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(value = Spawnier.MOD_ID, dist = Dist.CLIENT)
public class SpawnierClient {
    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(Spawnier.MOD_ID);
    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<ThrownSpawnEgg>> SPAWN_EGG =
            ENTITY_RENDERERS.registerRenderer(SpawnierEntityTypes.SPAWN_EGG, ThrownItemRenderer::new);

    public SpawnierClient(IEventBus modEventBus) {
        ENTITY_RENDERERS.register(modEventBus);
    }
}