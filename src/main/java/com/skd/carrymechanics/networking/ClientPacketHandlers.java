package com.skd.carrymechanics.networking;

import com.skd.carrymechanics.carry.CarryData;
import com.skd.carrymechanics.carry.CarryDataCapability;
import com.skd.carrymechanics.scripting.CarryScript;
import com.skd.carrymechanics.scripting.ScriptManager;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

public class ClientPacketHandlers {

    public static void handleStartRiding(ClientboundStartRidingPacket packet) {
        Player player = Minecraft.getInstance().player;
        if (player == null) return;
        Entity entity = player.level().getEntity(packet.entityId());
        if (entity != null) {
            if (packet.ride()) {
                entity.startRiding(player, true, false);
            } else {
                entity.stopRiding();
            }
        }
    }

    public static void handleStartRidingOther(ClientboundStartRidingOtherPlayerPacket packet) {
        var level = Minecraft.getInstance().level;
        if (level == null) return;
        Entity carrier = level.getEntity(packet.carrierId());
        Entity passenger = level.getEntity(packet.passengerId());
        if (carrier != null && passenger != null) {
            if (packet.startRiding()) {
                passenger.startRiding(carrier, true, false);
            } else {
                passenger.stopRiding();
            }
        }
    }

    public static void handleSyncCarryData(ClientboundSyncCarryDataPacket packet) {
        var level = Minecraft.getInstance().level;
        if (level == null) return;
        if (level.getEntity(packet.entityId()) instanceof Player player) {
            player.getCapability(CarryDataCapability.CARRY_DATA)
                    .ifPresent(holder -> holder.set(new CarryData(packet.data())));
        }
    }

    public static void handleSyncScripts(ClientboundSyncScriptsPacket packet) {
        packet.scriptsNbt().ifPresent(tag -> {
            List<CarryScript> scripts = new ArrayList<>();
            if (tag.contains("scripts")) {
                ListTag list = tag.getList("scripts").orElse(new ListTag());
                for (int i = 0; i < list.size(); i++) {
                    Tag st = list.get(i);
                    CarryScript.CODEC.parse(NbtOps.INSTANCE, st).result().ifPresent(scripts::add);
                }
            }
            ScriptManager.setScripts(scripts);
        });
    }
}
