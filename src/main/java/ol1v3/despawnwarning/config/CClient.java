package ol1v3.despawnwarning.config;

import ol1v3.despawnwarning.DespawnTimers;
import toni.lib.config.ConfigBase;

public class CClient extends ConfigBase {

    public final ConfigBool enabled = b(true, "Enabled",
        "Make dropped items flash before they despawn.");
    public final ConfigInt warningStart = i(30, 1, DespawnTimers.MAX_SECONDS, "Warning Start",
        "How many seconds before an item despawns it starts flashing (slowly).");
    public final ConfigInt fasterAt = i(20, 0, DespawnTimers.MAX_SECONDS, "Faster At",
        "Seconds left when the flashing gets faster.");
    public final ConfigInt fastestAt = i(10, 0, DespawnTimers.MAX_SECONDS, "Fastest At",
        "Seconds left when the flashing gets fastest.");
    public final ConfigInt slowInterval = i(20, 2, 100, "Slow Blink Interval",
        "Ticks from one blink to the next at the start (20 ticks = 1 second).");
    public final ConfigInt fasterInterval = i(10, 2, 100, "Faster Blink Interval",
        "Ticks from one blink to the next from Faster At.");
    public final ConfigInt fastestInterval = i(5, 2, 100, "Fastest Blink Interval",
        "Ticks from one blink to the next from Fastest At.");
    public final ConfigInt fallbackDespawnTime = i(300, 1, 3600, "Despawn Time Without Server Mod",
        "On servers without Despawn Warning: how many seconds dropped items last there (vanilla: 300).",
        "The game counts from when you first saw the item, so items you find already lying around may flash late.",
        "With Despawn Warning on the server (and always in singleplayer) the server's real timers are used instead.");

    @Override
    public String getName() {
        return "client";
    }
}
