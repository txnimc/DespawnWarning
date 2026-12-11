package ol1v3.despawnwarning.client;

import java.lang.ref.WeakReference;
import ol1v3.despawnwarning.DespawnTimerHolder;
import ol1v3.despawnwarning.DespawnTimers;
import ol1v3.despawnwarning.config.AllConfigs;
import ol1v3.despawnwarning.config.CClient;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.item.ItemEntity;

/** Client side: works out how long a dropped item has left, and whether it is blinked out right now. */
public final class ClientTimers {
    /** The connection whose server said hello (has the mod). Weak, so an old connection isn't kept. */
    private static WeakReference<Object> moddedServer = new WeakReference<>(null);

    private ClientTimers() {
    }

    public static void serverHello() {
        moddedServer = new WeakReference<>(Minecraft.getInstance().getConnection());
    }

    /** Forget the server's hello, as on a server without the mod (playtests). */
    public static void forgetServer() {
        moddedServer = new WeakReference<>(null);
    }

    /** Whether the server we're on reports real timers. */
    public static boolean serverReports() {
        Object connection = Minecraft.getInstance().getConnection();
        return connection != null && moddedServer.get() == connection;
    }

    /** Ticks until the item despawns, or -1 when unknown or never. */
    public static int ticksLeft(ItemEntity item, CClient config) {
        DespawnTimerHolder holder = (DespawnTimerHolder) item;
        int reported = holder.despawnwarning$serverTicksLeft();
        if (reported >= 0) return Math.max(0, reported - (item.tickCount - holder.despawnwarning$reportedAt()));
        if (serverReports()) return -1;
        // A server without the mod: the client's own age counts from when this client first saw the item.
        int age = item.getAge();
        if (age == DespawnTimers.INFINITE_AGE) return -1;
        return Math.max(0, config.fallbackDespawnTime.get() * 20 - age);
    }

    public static boolean hidden(ItemEntity item) {
        CClient c = AllConfigs.client();
        if (c == null || !c.enabled.get()) return false;
        return DespawnTimers.hidden(ticksLeft(item, c), c.warningStart.get(), c.fasterAt.get(), c.fastestAt.get(),
            c.slowInterval.get(), c.fasterInterval.get(), c.fastestInterval.get());
    }
}
