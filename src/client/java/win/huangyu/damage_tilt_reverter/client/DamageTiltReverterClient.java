package win.huangyu.damage_tilt_reverter.client;

import net.fabricmc.api.ClientModInitializer;
import win.huangyu.damage_tilt_reverter.DamageTiltReverterConfigManager;

public class DamageTiltReverterClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        DamageTiltReverterConfigManager.register();
    }
}
