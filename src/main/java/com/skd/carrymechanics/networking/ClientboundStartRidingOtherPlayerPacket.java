package com.skd.carrymechanics.networking;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

public record ClientboundStartRidingOtherPlayerPacket(int carrierId, int passengerId, boolean startRiding) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(carrierId);
        buf.writeInt(passengerId);
        buf.writeBoolean(startRiding);
    }

    public static ClientboundStartRidingOtherPlayerPacket decode(FriendlyByteBuf buf) {
        return new ClientboundStartRidingOtherPlayerPacket(buf.readInt(), buf.readInt(), buf.readBoolean());
    }

    public static void handle(ClientboundStartRidingOtherPlayerPacket packet, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> ClientPacketHandlers.handleStartRidingOther(packet));
        context.setPacketHandled(true);
    }
}
