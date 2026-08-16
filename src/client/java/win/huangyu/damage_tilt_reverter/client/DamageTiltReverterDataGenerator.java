package win.huangyu.damage_tilt_reverter.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class DamageTiltReverterDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(DamageTiltReverterEnglishLangProvider::new);
        pack.addProvider(DamageTiltReverterSimplifiedChineseLangProvider::new);
    }
}
