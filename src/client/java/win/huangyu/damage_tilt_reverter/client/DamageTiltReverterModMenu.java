package win.huangyu.damage_tilt_reverter.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfigClient;
import win.huangyu.damage_tilt_reverter.DamageTiltReverterConfig;

public final class DamageTiltReverterModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> AutoConfigClient.getConfigScreen(DamageTiltReverterConfig.class, parent).get();
    }
}
