package io.github.mortuusars.thief.neoforge.event;

import io.github.mortuusars.thief.Thief;
import io.github.mortuusars.thief.event.CommonEvents;
import io.github.mortuusars.thief.event.ServerEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = Thief.ID)
public class NeoForgeCommonEvents {
    @SubscribeEvent
    public static void onBlockDestroyed(BreakBlockEvent event) {
        if (event.getPlayer() instanceof ServerPlayer serverPlayer) {
            ServerEvents.onBlockDestroyedByPlayer(serverPlayer, event.getPos(), event.getState());
        }
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            ServerEvents.onBlockInteract(serverPlayer, event.getPos(), event.getHand());
        }
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (CommonEvents.onEntityInteracted(event.getEntity(), event.getHand(), event.getTarget()) != InteractionResult.PASS) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onEntityInteract(LivingDeathEvent event) {
        if (event.getSource().getEntity() instanceof ServerPlayer player) {
            ServerEvents.onEntityKilled(player, event.getEntity(), event.getSource());
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        CommonEvents.onPlayerTick(event.getEntity());
    }

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        CommonEvents.registerCommands(event.getDispatcher(), event.getBuildContext(), event.getCommandSelection());
    }
}