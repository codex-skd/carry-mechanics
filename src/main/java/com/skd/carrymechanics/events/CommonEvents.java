package com.skd.carrymechanics.events;

import com.skd.carrymechanics.carry.*;
import com.skd.carrymechanics.command.CommandCarryMechanics;
import com.skd.carrymechanics.networking.NetworkHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.Result;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public class CommonEvents {

    /**
     * Forge 26.x uses EventBus 7: every event exposes its own static BUS, and a listener of a
     * cancellable event returns true to cancel it.
     */
    public static void register() {
        PlayerInteractEvent.RightClickBlock.BUS.addListener(CommonEvents::onBlockClick);
        PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(CommonEvents::onEntityRightClick);
        RegisterCommandsEvent.BUS.addListener(CommonEvents::onRegisterCommands);
        TickEvent.ServerTickEvent.Post.BUS.addListener(CommonEvents::onServerTick);
        PlayerEvent.BreakSpeed.BUS.addListener(CommonEvents::onBreakSpeed);
        AttackEntityEvent.BUS.addListener(CommonEvents::onAttackEntity);
        AttachCapabilitiesEvent.Entities.BUS.addListener(CommonEvents::onAttachCapabilities);
        PlayerEvent.Clone.BUS.addListener(CommonEvents::onPlayerClone);
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(CommonEvents::onPlayerLoggedIn);
        PlayerEvent.PlayerRespawnEvent.BUS.addListener(CommonEvents::onPlayerRespawn);
        PlayerEvent.PlayerChangedDimensionEvent.BUS.addListener(CommonEvents::onPlayerChangedDimension);
        PlayerEvent.StartTracking.BUS.addListener(CommonEvents::onStartTracking);
    }

    private static boolean onBlockClick(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        Level level = event.getLevel();
        if (level.isClientSide()) return false;

        CarryData data = CarryDataManager.getCarryData(player);

        if (data.isCarrying()) {
            boolean placed;
            if (data.isCarrying(CarryData.CarryType.BLOCK)) {
                placed = PlacementHandler.tryPlaceBlock((ServerPlayer) player, event.getPos(), event.getFace(), (bp, bs) -> true);
            } else {
                placed = PlacementHandler.tryPlaceEntity((ServerPlayer) player, event.getPos(), event.getFace(), (v, e) -> true);
            }
            if (placed) {
                event.setUseBlock(Result.DENY);
                event.setUseItem(Result.DENY);
                event.setCancellationResult(InteractionResult.SUCCESS);
                return true;
            }
        } else {
            boolean picked = PickupHandler.tryPickUpBlock((ServerPlayer) player, event.getPos(), level, (state, bp) -> true);
            if (picked) {
                event.setUseBlock(Result.DENY);
                event.setUseItem(Result.DENY);
                event.setCancellationResult(InteractionResult.SUCCESS);
                return true;
            }
        }
        return false;
    }

    private static boolean onEntityRightClick(PlayerInteractEvent.EntityInteractSpecific event) {
        Player player = event.getEntity();
        Level level = event.getLevel();
        if (level.isClientSide()) return false;

        Entity target = event.getTarget();
        CarryData data = CarryDataManager.getCarryData(player);

        if (!data.isCarrying()) {
            if (PickupHandler.tryPickupEntity((ServerPlayer) player, target, e -> true)) {
                event.setCancellationResult(InteractionResult.SUCCESS);
                return true;
            }
        } else if (data.isCarrying(CarryData.CarryType.ENTITY) || data.isCarrying(CarryData.CarryType.PLAYER)) {
            PlacementHandler.tryStackEntity((ServerPlayer) player, target);
        }
        return false;
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandCarryMechanics.register(event.getDispatcher());
    }

    private static void onServerTick(TickEvent.ServerTickEvent.Post event) {
        for (ServerPlayer player : event.server().getPlayerList().getPlayers()) {
            CarryData data = CarryDataManager.getCarryData(player);
            if (!data.isCarrying()) continue;
            if (player.tickCount == 1) CarryDataManager.setCarryData(player, data);
            data.getActiveScript().ifPresent(script -> {
                String loopCmd = script.effects().commandLoop();
                if (!loopCmd.isEmpty()) {
                    var server = ((ServerLevel) player.level()).getServer();
                    var source = server.createCommandSourceStack().withPosition(player.position()).withEntity(player);
                    server.getCommands().performPrefixedCommand(source, loopCmd.replace("@p", player.getGameProfile().name()));
                }
            });
            player.getInventory().setSelectedSlot(data.getSelected());
            PickupHandler.refreshSlowness(player);
            // Prevent jumping by canceling upward motion
            var motion = player.getDeltaMovement();
            if (motion.y > 0) {
                player.setDeltaMovement(motion.x, 0, motion.z);
                player.hurtMarked = true;
            }
        }
    }

    private static boolean onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        if (player == null) return false;
        return CarryDataManager.getCarryData(player).isCarrying() && !ConfigAccess.HIT_WHILE_CARRYING.get();
    }

    private static boolean onAttackEntity(AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player == null) return false;
        return CarryDataManager.getCarryData(player).isCarrying() && !ConfigAccess.HIT_WHILE_CARRYING.get();
    }

    private static void onAttachCapabilities(AttachCapabilitiesEvent.Entities event) {
        if (event.getObject() instanceof Player) {
            CarryDataCapability.Provider provider = new CarryDataCapability.Provider();
            event.addCapability(CarryDataCapability.ID, provider);
            event.addListener(provider::invalidate);
        }
    }

    private static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) return;
        Player original = event.getOriginal();
        original.reviveCaps();
        CarryData data = CarryDataManager.getCarryData(original);
        event.getEntity().getCapability(CarryDataCapability.CARRY_DATA)
                .ifPresent(holder -> holder.set(new CarryData(data.getFullNbt().copy())));
        original.invalidateCaps();
    }

    private static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) CarryDataManager.sync(player);
    }

    private static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) CarryDataManager.sync(player);
    }

    private static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) CarryDataManager.sync(player);
    }

    private static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getTarget() instanceof Player target && event.getEntity() instanceof ServerPlayer tracker) {
            NetworkHelper.sendToPlayer(tracker, CarryDataManager.createSyncPacket(target));
        }
    }
}
