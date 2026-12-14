package com.skd.carrymechanics.networking;

import net.minecraft.network.FriendlyByteBuf;

public record ClientboundStartRidingPacket(int entityId, boolean ride) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeBoolean(ride);
    }

    public static ClientboundStartRidingPacket decode(FriendlyByteBuf buf) {
        return new ClientboundStartRidingPacket(buf.readInt(), buf.readBoolean());
    }
}
