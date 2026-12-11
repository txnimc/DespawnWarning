package ol1v3.despawnwarning.mixin;

import ol1v3.despawnwarning.DespawnTimerHolder;
import ol1v3.despawnwarning.DespawnTimers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Server side: once a second, while a minute or less is left, tells the players tracking the item how long it has
 * (an entity event, see {@link DespawnTimers}). Client side: holds the last report.
 */
@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin implements DespawnTimerHolder {
    @Unique
    private int despawnwarning$serverTicksLeft = -1;
    @Unique
    private int despawnwarning$reportedAt;

    @Inject(method = "tick", at = @At("RETURN"))
    private void despawnwarning$sendTimer(CallbackInfo ci) {
        ItemEntity self = (ItemEntity) (Object) this;
        if (!(self.level() instanceof ServerLevel level) || self.isRemoved()) return;
        int age = self.getAge();
        if (age == DespawnTimers.INFINITE_AGE) return;
        //? if fabric {
        int lifespan = 6000;
        //?} else {
        /*int lifespan = self.lifespan;
        *///?}
        int left = lifespan - age;
        if (left <= 0 || left > DespawnTimers.MAX_SECONDS * 20 || left % 20 != 0) return;
        level.broadcastEntityEvent(self, DespawnTimers.encode(left / 20));
    }

    @Override
    public int despawnwarning$serverTicksLeft() {
        return despawnwarning$serverTicksLeft;
    }

    @Override
    public int despawnwarning$reportedAt() {
        return despawnwarning$reportedAt;
    }

    @Override
    public void despawnwarning$report(int ticksLeft, int tickCount) {
        despawnwarning$serverTicksLeft = ticksLeft;
        despawnwarning$reportedAt = tickCount;
    }
}
