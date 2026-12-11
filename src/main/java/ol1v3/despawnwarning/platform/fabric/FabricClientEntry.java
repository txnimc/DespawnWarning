package ol1v3.despawnwarning.platform.fabric;

//? fabric {
import ol1v3.despawnwarning.DespawnWarningClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DespawnWarningClient.init();
    }
}
//?}
