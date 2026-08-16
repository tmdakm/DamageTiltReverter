package win.huangyu.damage_tilt_reverter;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = DamageTiltReverter.MOD_ID)
public class DamageTiltReverterConfig implements ConfigData {
    @ConfigEntry.Gui.Tooltip
    public boolean enabled = true;
}
