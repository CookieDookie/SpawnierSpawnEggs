package cookiedookie.spawnier.mixin;

import cookiedookie.spawnier.component.SpawnierDataComponents;
import cookiedookie.spawnier.entity.ThrownSpawnEgg;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Spawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpawnEggItem.class)
public abstract class SpawnEggItemMixin extends Item implements ProjectileItem {
    public SpawnEggItemMixin(Item.Properties properties) {
        super(properties);
    }

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private static void cancelUseOnInteraction(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        if (!(context.getLevel().getBlockEntity(context.getClickedPos()) instanceof Spawner)) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void throwProjectile(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack itemStack = player.getItemInHand(hand);
        boolean wasMourningShell = itemStack.getOrDefault(SpawnierDataComponents.WAS_MOURNING_SHELL, false);

        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.EGG_THROW,
                SoundSource.PLAYERS,
                0.5F,
                0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F)
        );

        if (level instanceof ServerLevel serverLevel) {
            Projectile.spawnProjectileFromRotation(
                    ThrownSpawnEgg::new,
                    serverLevel,
                    itemStack,
                    player,
                    0.0F,
                    1.5F,
                    1.0F
            );
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        itemStack.consume(1, wasMourningShell ? null : player);
        cir.setReturnValue(InteractionResult.SUCCESS);
    }

    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack itemStack, Direction direction) {
        return new ThrownSpawnEgg(level, position.x(), position.y(), position.z(), itemStack);
    }
}