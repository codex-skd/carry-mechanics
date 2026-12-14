package com.skd.carrymechanics.networking;

import com.skd.carrymechanics.carry.CarryData;
import net.minecraft.network.FriendlyByteBuf;

import java.util.UUID;

public record ClientboundSyncCarryDataPacket(UUID playerUuid, CarryData data) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeUUID(playerUuid);
        buf.writeNbt(data.getFullNbt());
    }

    public static ClientboundSyncCarryDataPacket decode(FriendlyByteBuf buf) {
        UUID uuid = buf.readUUID();
        net.minecraft.nbt.CompoundTag tag = buf.readNbt();
        return new ClientboundSyncCarryDataPacket(uuid, new CarryData(tag));
    }
}
