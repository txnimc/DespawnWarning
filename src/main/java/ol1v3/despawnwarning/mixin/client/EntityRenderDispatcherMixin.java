package ol1v3.despawnwarning.mixin.client;

import ol1v3.despawnwarning.client.ClientTimers;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The flashing: an item close to despawning is skipped by the renderer during the "off" part of each blink. */
@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    //? if >=26.4 {
    private <E extends Entity> void despawnwarning$blink(E entity, Frustum frustum, double x, double y, double z, float partialTicks, CallbackInfoReturnable<Boolean> cir) {
    //?} else {
    /*private <E extends Entity> void despawnwarning$blink(E entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
    *///?}
        if (entity instanceof ItemEntity item && ClientTimers.hidden(item)) cir.setReturnValue(false);
    }
}
