package com.skd.carrymechanics.networking;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

public record ClientboundStartRidingPacket(int entityId, boolean ride) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeBoolean(ride);
    }

    public static ClientboundStartRidingPacket decode(FriendlyByteBuf buf) {
        return new ClientboundStartRidingPacket(buf.readInt(), buf.readBoolean());
    }

    public static void handle(ClientboundStartRidingPacket packet, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> ClientPacketHandlers.handleStartRiding(packet));
        context.setPacketHandled(true);
    }
}
