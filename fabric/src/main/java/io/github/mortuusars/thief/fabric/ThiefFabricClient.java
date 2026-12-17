package io.github.mortuusars.thief.fabric;

import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;
import io.github.mortuusars.thief.Thief;
import io.github.mortuusars.thief.ThiefClient;
import io.github.mortuusars.thief.fabric.client.render.VillagerReputationTooltipElement;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;

public class ThiefFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ThiefClient.init();
        ConfigScreenFactoryRegistry.INSTANCE.register(Thief.ID, ConfigurationScreen::new);
        HudElementRegistry.addLast(Thief.identifier("villager_repuitation_tooltip"), new VillagerReputationTooltipElement());
    }
}
