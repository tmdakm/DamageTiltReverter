package win.huangyu.damage_tilt_reverter.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class DamageTiltReverterEnglishLangProvider extends FabricLanguageProvider {
    protected DamageTiltReverterEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.title", "Damage Tilt Reverter");
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.option.enabled", "Enable Mod");
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.option.enabled.@Tooltip", "Select 'Yes' to enable the mod.");
    }
}
