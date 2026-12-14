package com.skd.carrymechanics.client;

import com.skd.carrymechanics.PacketIds;
import com.skd.carrymechanics.client.keybinds.CarryKeybinds;
import com.skd.carrymechanics.carry.CarryDataManager;
import com.skd.carrymechanics.networking.ClientboundStartRidingOtherPlayerPacket;
import com.skd.carrymechanics.networking.ClientboundStartRidingPacket;
import com.skd.carrymechanics.networking.ClientboundSyncCarryDataPacket;
import com.skd.carrymechanics.networking.ClientboundSyncScriptsPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class CarryMechanicsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        KeyBindingHelper.registerKeyBinding(CarryKeybinds.CARRY_KEY);

        ClientPlayNetworking.registerGlobalReceiver(PacketIds.START_RIDING, (client, handler, buf, responseSender) -> {
            ClientboundStartRidingPacket packet = ClientboundStartRidingPacket.decode(buf);
            client.execute(() -> {
                Player player = client.player;
                if (player == null) return;
                Entity entity = player.level().getEntity(packet.entityId());
                if (entity != null) {
                    if (packet.ride()) {
                        entity.startRiding(player, true);
                    } else {
                        entity.stopRiding();
                    }
                }
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(PacketIds.START_RIDING_OTHER, (client, handler, buf, responseSender) -> {
            ClientboundStartRidingOtherPlayerPacket packet = ClientboundStartRidingOtherPlayerPacket.decode(buf);
            client.execute(() -> {
                var level = client.level;
                if (level == null) return;
                Entity carrier = level.getEntity(packet.carrierId());
                Entity passenger = level.getEntity(packet.passengerId());
                if (carrier != null && passenger != null) {
                    if (packet.startRiding()) {
                        passenger.startRiding(carrier, true);
                    } else {
                        passenger.stopRiding();
                    }
                }
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(PacketIds.SYNC_SCRIPTS, (client, handler, buf, responseSender) -> {
            ClientboundSyncScriptsPacket packet = ClientboundSyncScriptsPacket.decode(buf);
            client.execute(() -> ClientboundSyncScriptsPacket.apply(packet));
        });

        ClientPlayNetworking.registerGlobalReceiver(PacketIds.SYNC_CARRY_DATA, (client, handler, buf, responseSender) -> {
            ClientboundSyncCarryDataPacket packet = ClientboundSyncCarryDataPacket.decode(buf);
            client.execute(() -> CarryDataManager.set(packet.playerUuid(), packet.data()));
        });

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            Player player = mc.player;
            if (player == null) return;
            var data = CarryDataManager.getCarryData(player);
            if (data.isCarrying()) {
                player.getInventory().selected = data.getSelected();
            }
        });
    }
}
