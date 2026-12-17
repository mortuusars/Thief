package io.github.mortuusars.thief.neoforge;

import io.github.mortuusars.thief.Config;
import io.github.mortuusars.thief.Thief;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(Thief.ID)
public class ThiefNeoForge {
    public ThiefNeoForge(ModContainer container) {
        Thief.init();

        container.registerConfig(ModConfig.Type.SYNCED, Config.Synced.SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, Config.Client.SPEC);

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ThiefNeoForgeClient.init(container);
        }
    }
}