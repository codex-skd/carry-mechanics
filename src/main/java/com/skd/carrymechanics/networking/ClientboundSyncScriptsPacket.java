package com.skd.carrymechanics.networking;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

import java.util.Optional;

public record ClientboundSyncScriptsPacket(Optional<CompoundTag> scriptsNbt) {

    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(scriptsNbt.isPresent());
        scriptsNbt.ifPresent(tag -> buf.writeNbt(tag));
    }

    public static ClientboundSyncScriptsPacket decode(FriendlyByteBuf buf) {
        if (buf.readBoolean()) {
            CompoundTag tag = buf.readNbt();
            return new ClientboundSyncScriptsPacket(Optional.ofNullable(tag));
        }
        return new ClientboundSyncScriptsPacket(Optional.empty());
    }

    public static void handle(ClientboundSyncScriptsPacket packet, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> ClientPacketHandlers.handleSyncScripts(packet));
        context.setPacketHandled(true);
    }
}
