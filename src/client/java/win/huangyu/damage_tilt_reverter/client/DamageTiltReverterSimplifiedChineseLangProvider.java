package win.huangyu.damage_tilt_reverter.client;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class DamageTiltReverterSimplifiedChineseLangProvider extends FabricLanguageProvider {
    protected DamageTiltReverterSimplifiedChineseLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.title", "Damage Tilt Reverter");
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.option.enabled", "启用模组");
        translationBuilder.add("text.autoconfig.damage_tilt_reverter.option.enabled.@Tooltip", "选择 '是' 以启用此模组。");
    }
}
