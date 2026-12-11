package ol1v3.despawnwarning.mixin;

import ol1v3.despawnwarning.DespawnTimers;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=1.20.2 {
import net.minecraft.server.network.CommonListenerCookie;
//?}

/** Tells each joining player that this server reports item timers, so their client stops guessing. */
@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "placeNewPlayer", at = @At("RETURN"))
    //? if >=1.20.2 {
    private void despawnwarning$hello(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
    //?} else {
    /*private void despawnwarning$hello(Connection connection, ServerPlayer player, CallbackInfo ci) {
    *///?}
        if (player.connection != null) player.connection.send(new ClientboundEntityEventPacket(player, DespawnTimers.HELLO));
    }
}
