package ol1v3.despawnwarning;

/** Added to ItemEntity by a mixin: the last time left the server reported, client side. */
public interface DespawnTimerHolder {
    /** Ticks left as the server reported, or -1 if it never did. */
    int despawnwarning$serverTicksLeft();

    /** The item's tickCount when that report came. */
    int despawnwarning$reportedAt();

    void despawnwarning$report(int ticksLeft, int tickCount);
}
