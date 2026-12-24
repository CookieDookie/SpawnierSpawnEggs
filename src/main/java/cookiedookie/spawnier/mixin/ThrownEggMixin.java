package cookiedookie.spawnier.mixin;

import cookiedookie.spawnier.item.SpawnierItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEgg.class)
public abstract class ThrownEggMixin extends ThrowableItemProjectile {
    @Shadow @Final
    private static EntityDimensions ZERO_SIZED_DIMENSIONS;

    public ThrownEggMixin(EntityType<? extends ThrownEggMixin> type, Level level) {
        super(type, level);
    }

    @Inject(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;broadcastEntityEvent(Lnet/minecraft/world/entity/Entity;B)V"))
    private void spawnEggshell(CallbackInfo ci) {
        if (this.level() instanceof ServerLevel level && this.random.nextInt(4) == 0) {
            ItemEntity eggshell = this.spawnAtLocation(level, this.getEggshellType());
            if (eggshell != null) eggshell.fudgePositionAfterSizeChange(ZERO_SIZED_DIMENSIONS);
        }
    }

    @Unique
    private DeferredItem<Item> getEggshellType() {
        ItemStack itemStack = this.getItem();
        if (itemStack.is(Items.BLUE_EGG)) return SpawnierItems.BLUE_EGGSHELL;
        if (itemStack.is(Items.BROWN_EGG)) return SpawnierItems.BROWN_EGGSHELL;
        return SpawnierItems.EGGSHELL;
    }
}