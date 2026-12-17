package com.atom.lib.platform.neoforge;

import com.atom.lib.client.render.GlContext;
import com.atom.lib.layout.internal.YogaNatives;
import com.atom.lib.natives.ClientNatives;
import net.neoforged.fml.loading.FMLPaths;
import org.lwjgl.sdl.SDLVideo;

/**
 * Client-only wiring for NeoForge 26.3. Loaded only through the dist guard in
 * {@link AtomLibMod}, so a dedicated server never touches client or native code.
 */
final class AtomLibClient {
    private AtomLibClient() { }

    static void init() {
        GlContext.setProvider(SDLVideo::SDL_GL_GetCurrentContext);
        ClientNatives.start(FMLPaths.GAMEDIR.get(), YogaNatives::hasConfiguredNative,
                YogaNatives::usePreparedNative, YogaNatives::initializePreparedNative);
    }
}