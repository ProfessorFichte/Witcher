package net.witcher_rpg.compat.jewelry;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.jewelry.api.datagen.GemCutGenerator;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class WitcherGlyphRunestoneCuts extends GemCutGenerator {
    public WitcherGlyphRunestoneCuts(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void generate(Entries entries) {
        for (var cut : WitcherGemCuts.CUTS) {
            entries.add(cut.entry());
        }
    }

    @Override
    public String getName() {
        return "witcher_rpg gem cuts";
    }
}
