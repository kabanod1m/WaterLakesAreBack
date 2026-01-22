package org.winglessbirds.waterlakesareback.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import org.winglessbirds.waterlakesareback.world.gen.feature.LakeWaterPlacedFeatures;

import java.util.function.Predicate;

public class ModBiomeModifications {

    public static boolean init () {
        Predicate<BiomeSelectionContext> nonDesertBiomes = BiomeSelectors.excludeByKey(BiomeKeys.DESERT);
        Predicate<BiomeSelectionContext> nonNetherBiomes = BiomeSelectors.tag(BiomeTags.IS_NETHER).negate();
        Predicate<BiomeSelectionContext> nonEndBiomes = BiomeSelectors.tag(BiomeTags.IS_END).negate();

        BiomeModifications.addFeature(
                nonDesertBiomes.and(nonNetherBiomes).and(nonEndBiomes), // surface variant everywhere but in deserts, nether biomes, and end biomes
                GenerationStep.Feature.LAKES, LakeWaterPlacedFeatures.LAKE_WATER_SURFACE);
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(BiomeKeys.DESERT), // reduced chance variant only in deserts
                GenerationStep.Feature.LAKES, LakeWaterPlacedFeatures.LAKE_WATER_SURFACE_DESERT);
        BiomeModifications.addFeature(
                BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), // underground variant only in all overworld biomes
                GenerationStep.Feature.LAKES, LakeWaterPlacedFeatures.LAKE_WATER_UNDERGROUND);

        return true;
    }

}
