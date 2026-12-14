package com.skd.carrymechanics.networking;

import net.minecraft.network.FriendlyByteBuf;

public record ClientboundStartRidingOtherPlayerPacket(int carrierId, int passengerId, boolean startRiding) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(carrierId);
        buf.writeInt(passengerId);
        buf.writeBoolean(startRiding);
    }

    public static ClientboundStartRidingOtherPlayerPacket decode(FriendlyByteBuf buf) {
        return new ClientboundStartRidingOtherPlayerPacket(buf.readInt(), buf.readInt(), buf.readBoolean());
    }
}
