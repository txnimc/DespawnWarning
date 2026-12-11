package ol1v3.despawnwarning.mixin.client;

import ol1v3.despawnwarning.DespawnTimerHolder;
import ol1v3.despawnwarning.DespawnTimers;
import ol1v3.despawnwarning.client.ClientTimers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Receives the server's timer reports (on items) and its hello (on the player). Items don't override this method. */
@Mixin(Entity.class)
public abstract class EntityEventMixin {
    @Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true)
    private void despawnwarning$receive(byte id, CallbackInfo ci) {
        Object self = this;
        if (id == DespawnTimers.HELLO && self instanceof Player) {
            ClientTimers.serverHello();
            ci.cancel();
        } else if (DespawnTimers.isTimer(id) && self instanceof DespawnTimerHolder holder) {
            holder.despawnwarning$report(DespawnTimers.decodeSeconds(id) * 20, ((Entity) self).tickCount);
            ci.cancel();
        }
    }
}
