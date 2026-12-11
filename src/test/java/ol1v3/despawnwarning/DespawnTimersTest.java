package ol1v3.despawnwarning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DespawnTimersTest {
    private static boolean hidden(int ticksLeft) {
        return DespawnTimers.hidden(ticksLeft, 30, 20, 10, 20, 10, 5);
    }

    private static int hiddenTicks(int fromTicks, int toTicks) {
        int n = 0;
        for (int t = fromTicks; t > toTicks; t--) if (hidden(t)) n++;
        return n;
    }

    @Test
    void timerBytesRoundTrip() {
        for (int s = 0; s <= DespawnTimers.MAX_SECONDS; s++) {
            byte b = DespawnTimers.encode(s);
            assertTrue(DespawnTimers.isTimer(b));
            assertEquals(s, DespawnTimers.decodeSeconds(b));
        }
        assertFalse(DespawnTimers.isTimer(DespawnTimers.HELLO));
        for (int vanilla = 0; vanilla <= 127; vanilla++) assertFalse(DespawnTimers.isTimer((byte) vanilla));
    }

    @Test
    void visibleBeforeTheWarning() {
        assertEquals(0, hiddenTicks(6000, 600));
        assertFalse(hidden(-1));
    }

    @Test
    void blinksFasterInThreeStages() {
        // 10 seconds each: 20-tick interval (10 blinks), 10-tick (20 blinks), 5-tick (40 blinks), 40% hidden each.
        assertEquals(80, hiddenTicks(600, 400));
        assertEquals(80, hiddenTicks(400, 200));
        assertEquals(80, hiddenTicks(200, 0));
        int blinks = 0;
        for (int t = 200; t > 0; t--) if (hidden(t) && !hidden(t + 1)) blinks++;
        assertEquals(40, blinks);
    }
}
