package com.azoolotl.heavenhell;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Starter entrypoint. Replace or extend this class with the actual mod initializer.
 */
public final class HeavenHellMod implements ModInitializer {
    public static final String MOD_ID = "heaven_hell";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Heaven & Hell initialized.");
    }
}
