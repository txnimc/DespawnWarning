package ol1v3.despawnwarning;

import ol1v3.despawnwarning.config.AllConfigs;

/** Client-only setup, called by each loader's client entry after {@link DespawnWarning#init}. Never runs on a dedicated server. */
public final class DespawnWarningClient {
    private DespawnWarningClient() {
    }

    public static void init() {
        AllConfigs.register();
        DespawnWarning.LOG.info("{} client ready", DespawnWarning.NAME);
    }
}
