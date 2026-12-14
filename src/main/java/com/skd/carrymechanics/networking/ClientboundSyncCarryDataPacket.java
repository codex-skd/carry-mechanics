package com.skd.carrymechanics.networking;

import com.skd.carrymechanics.carry.CarryDataSyncHandler;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

public record ClientboundSyncCarryDataPacket(int entityId, CompoundTag data) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        CarryDataSyncHandler.write(buf, data);
    }

    public static ClientboundSyncCarryDataPacket decode(FriendlyByteBuf buf) {
        return new ClientboundSyncCarryDataPacket(buf.readInt(), CarryDataSyncHandler.read(buf));
    }

    public static void handle(ClientboundSyncCarryDataPacket packet, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> ClientPacketHandlers.handleSyncCarryData(packet));
        context.setPacketHandled(true);
    }
}
