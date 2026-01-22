package org.winglessbirds.waterlakesareback;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.winglessbirds.waterlakesareback.world.gen.ModBiomeModifications;

public class WaterLakesAreBack implements ModInitializer {

    public static final String MODID = "waterlakesareback";
    public static final Logger LOG = LoggerFactory.getLogger(MODID);

    private static final String loginit = "Initializing " + MODID + ": ";

    @Override
    public void onInitialize () {
        LOG.debug(loginit + "BiomeModifications: " + ModBiomeModifications.init());
    }

}
