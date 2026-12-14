package com.skd.carrymechanics;

import com.skd.carrymechanics.networking.ClientboundStartRidingOtherPlayerPacket;
import com.skd.carrymechanics.networking.ClientboundStartRidingPacket;
import com.skd.carrymechanics.networking.ClientboundSyncCarryDataPacket;
import com.skd.carrymechanics.networking.ClientboundSyncScriptsPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public class PacketIds {
    public static final CustomPacketPayload.Type<ClientboundStartRidingPacket> START_RIDING = id("start_riding");
    public static final CustomPacketPayload.Type<ClientboundSyncScriptsPacket> SYNC_SCRIPTS = id("sync_scripts");
    public static final CustomPacketPayload.Type<ClientboundStartRidingOtherPlayerPacket> START_RIDING_OTHER = id("start_riding_other");
    public static final CustomPacketPayload.Type<ClientboundSyncCarryDataPacket> SYNC_CARRY_DATA = id("sync_carry_data");

    private static <T extends CustomPacketPayload> CustomPacketPayload.Type<T> id(String path) {
        return new CustomPacketPayload.Type<>(ResourceLocation.parse(CarryMechanics.MODID + ":" + path));
    }
}
