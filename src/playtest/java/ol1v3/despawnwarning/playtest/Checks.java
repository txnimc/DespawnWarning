package ol1v3.despawnwarning.playtest;

import java.util.ArrayList;
import java.util.List;
import ol1v3.comparator.api.CheckSet;
import ol1v3.despawnwarning.DespawnTimers;
import ol1v3.despawnwarning.client.ClientTimers;
import ol1v3.despawnwarning.config.AllConfigs;
import ol1v3.despawnwarning.config.CClient;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/** Despawn Warning's playtest checks (dev/playtest/client/despawn.txt). Dev runs only. */
public final class Checks implements CheckSet {
    private static List<ItemEntity> items(Item item) {
        List<ItemEntity> found = new ArrayList<>();
        for (Entity e : Minecraft.getInstance().level.entitiesForRendering()) {
            if (e instanceof ItemEntity i && i.getItem().is(item)) found.add(i);
        }
        return found;
    }

    /** "min max" ticks left for every item of that kind (-1 = unknown). */
    private static ol1v3.comparator.api.Checks.Result left(Item item, String arg) {
        String[] parts = arg.trim().split("\\s+");
        int min = Integer.parseInt(parts[0]), max = Integer.parseInt(parts[1]);
        List<ItemEntity> found = items(item);
        if (found.isEmpty()) return ol1v3.comparator.api.Checks.result(false, "no such items");
        CClient c = AllConfigs.client();
        StringBuilder detail = new StringBuilder();
        boolean ok = true;
        for (ItemEntity i : found) {
            int left = ClientTimers.ticksLeft(i, c);
            detail.append(left).append(' ');
            ok &= left >= min && left <= max;
        }
        return ol1v3.comparator.api.Checks.result(ok, found.size() + " items, ticks left " + detail.toString().trim());
    }

    @Override
    public void register() {
        ol1v3.comparator.api.Checks.register("server_hello", () -> ol1v3.comparator.api.Checks.result(
            ClientTimers.serverReports(), "server reports timers: " + ClientTimers.serverReports()));
        ol1v3.comparator.api.Checks.registerWithArgument("diamonds_left", arg -> left(Items.DIAMOND, arg));
        ol1v3.comparator.api.Checks.registerWithArgument("emeralds_left", arg -> left(Items.EMERALD, arg));
        ol1v3.comparator.api.Checks.register("diamonds_gone", () -> ol1v3.comparator.api.Checks.result(
            items(Items.DIAMOND).isEmpty(), items(Items.DIAMOND).size() + " diamonds left"));
        // The renderer hook agrees with the timer: hidden exactly when the blink pattern says so.
        ol1v3.comparator.api.Checks.register("blink_consistent", () -> {
            CClient c = AllConfigs.client();
            List<ItemEntity> found = items(Items.DIAMOND);
            if (found.isEmpty()) return ol1v3.comparator.api.Checks.result(false, "no diamonds");
            for (ItemEntity i : found) {
                int left = ClientTimers.ticksLeft(i, c);
                boolean expect = DespawnTimers.hidden(left, c.warningStart.get(), c.fasterAt.get(), c.fastestAt.get(),
                    c.slowInterval.get(), c.fasterInterval.get(), c.fastestInterval.get());
                if (expect != ClientTimers.hidden(i)) return ol1v3.comparator.api.Checks.result(false, "mismatch at " + left);
            }
            return ol1v3.comparator.api.Checks.result(true, found.size() + " diamonds consistent");
        });
        ol1v3.comparator.api.Checks.register("forget_server", () -> {
            ClientTimers.forgetServer();
            return ol1v3.comparator.api.Checks.result(!ClientTimers.serverReports(), "now acting as on a vanilla server");
        });
    }
}
