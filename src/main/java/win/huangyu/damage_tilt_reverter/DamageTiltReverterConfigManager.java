package win.huangyu.damage_tilt_reverter;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;

public final class DamageTiltReverterConfigManager {
    private DamageTiltReverterConfigManager() {
    }

    public static void register() {
        AutoConfig.register(DamageTiltReverterConfig.class, GsonConfigSerializer::new);
    }

    public static DamageTiltReverterConfig get() {
        return AutoConfig.getConfigHolder(DamageTiltReverterConfig.class).getConfig();
    }
}
