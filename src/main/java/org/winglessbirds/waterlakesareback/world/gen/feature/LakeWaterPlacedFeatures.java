package org.winglessbirds.waterlakesareback.world.gen.feature;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.PlacedFeature;
import org.winglessbirds.waterlakesareback.WaterLakesAreBack;

public class LakeWaterPlacedFeatures {

    public static final RegistryKey<PlacedFeature> LAKE_WATER_SURFACE = registerKey("lake_water_surface");
    public static final RegistryKey<PlacedFeature> LAKE_WATER_SURFACE_DESERT = registerKey("lake_water_surface_desert");
    public static final RegistryKey<PlacedFeature> LAKE_WATER_UNDERGROUND = registerKey("lake_water_underground");

    public static RegistryKey<PlacedFeature> registerKey (String name) {
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(WaterLakesAreBack.MODID, name));
    }

}
