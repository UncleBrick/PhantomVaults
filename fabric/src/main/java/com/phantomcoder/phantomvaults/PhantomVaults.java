package com.phantomcoder.phantomvaults;


import net.fabricmc.api.ModInitializer;


/**
 * Fabric entrypoint. Keep this tiny; common logic will be called later.
 */

public final class PhantomVaults implements ModInitializer {
    @Override
    public void onInitialize() {
        Constants.LOG.info("{} initialized (Fabric)", Constants.MOD_NAME);

// Hook common init here when ready, e.g.: CommonInit.init();
    }
}
