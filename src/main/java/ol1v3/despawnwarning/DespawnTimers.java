package ol1v3.despawnwarning;

/**
 * How the server tells clients the time left on a dropped item, and the flashing pattern. No game classes here, so it
 * is unit-tested without the game.
 *
 * <p>The timer rides on vanilla's entity event packet: the server sends a byte that vanilla never uses for the item
 * (one per second while 60 seconds or less are left), and one more to the joining player to say the server has the
 * mod. A client without the mod ignores unknown entity events, so a modded server stays open to vanilla players.
 */
public final class DespawnTimers {
    /** Longest warning the server reports, in seconds. */
    public static final int MAX_SECONDS = 60;
    /** Seconds left 0..MAX_SECONDS are sent as TIMER_BASE + seconds (-128..-68: no vanilla event uses these). */
    public static final byte TIMER_BASE = -128;
    /** Sent to a player when they join: this server reports real timers. */
    public static final byte HELLO = -67;
    /** Age vanilla uses for items that never despawn. */
    public static final int INFINITE_AGE = -32768;

    private DespawnTimers() {
    }

    public static byte encode(int secondsLeft) {
        return (byte) (TIMER_BASE + Math.max(0, Math.min(MAX_SECONDS, secondsLeft)));
    }

    public static boolean isTimer(byte id) {
        return id >= TIMER_BASE && id <= TIMER_BASE + MAX_SECONDS;
    }

    public static int decodeSeconds(byte id) {
        return id - TIMER_BASE;
    }

    /**
     * Whether the item is in the "off" part of a blink. Above {@code startSeconds} it never is. Then the blink interval
     * is {@code slow} ticks, {@code faster} ticks from {@code fasterSeconds} left, {@code fastest} from
     * {@code fastestSeconds} left. The item is hidden for 40% of each interval.
     */
    public static boolean hidden(int ticksLeft, int startSeconds, int fasterSeconds, int fastestSeconds,
                                 int slow, int faster, int fastest) {
        if (ticksLeft < 0 || ticksLeft > startSeconds * 20) return false;
        int interval = ticksLeft > fasterSeconds * 20 ? slow : ticksLeft > fastestSeconds * 20 ? faster : fastest;
        if (interval < 2) return false;
        int off = Math.max(1, interval * 2 / 5);
        return ticksLeft % interval < off;
    }
}
