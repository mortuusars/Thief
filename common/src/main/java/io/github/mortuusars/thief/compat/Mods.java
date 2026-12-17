package io.github.mortuusars.thief.compat;

import io.github.mortuusars.mortaar.Platform;

public class Mods {
    public static final Mod LITHOSTITCHED = new Mod("lithostitched");

    public record Mod(String id) {
        public boolean isLoaded() {
            return Platform.isModLoaded(id);
        }
    }
}