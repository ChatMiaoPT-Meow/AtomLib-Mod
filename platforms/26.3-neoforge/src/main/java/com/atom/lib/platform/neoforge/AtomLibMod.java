package com.atom.lib.platform.neoforge;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

/** Safe on a dedicated server: no client signatures or native initialization. */
@Mod("atomlib")
public final class AtomLibMod {
    public AtomLibMod() {
        if (FMLEnvironment.getDist().isClient()) {
            AtomLibClient.init();
        }
    }
}