package com.skd.carrymechanics.carry;

import com.skd.carrymechanics.PacketIds;
import com.skd.carrymechanics.networking.ClientboundSyncCarryDataPacket;
import com.skd.carrymechanics.networking.NetworkHelper;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public class CarryDataSyncHandler {

    public static void sync(ServerPlayer player) {
        ClientboundSyncCarryDataPacket packet = createSyncPacket(player);
        NetworkHelper.sendToTrackingAndSelf(player, PacketIds.SYNC_CARRY_DATA, packet::encode);
    }

    public static ClientboundSyncCarryDataPacket createSyncPacket(Player player) {
        return new ClientboundSyncCarryDataPacket(player.getUUID(), getCarryData(player).clone());
    }

    public static CarryData getCarryData(Player player) {
        return CarryDataManager.getCarryData(player);
    }

    public static void syncOnJoin(ServerPlayer joined) {
        for (var entry : CarryDataManager.entrySet()) {
            if (entry.getValue().isCarrying()) {
                ServerPlayNetworking.send(joined, PacketIds.SYNC_CARRY_DATA,
                        NetworkHelperCreateBuf(new ClientboundSyncCarryDataPacket(entry.getKey(), entry.getValue())));
            }
        }
    }

    private static net.minecraft.network.FriendlyByteBuf NetworkHelperCreateBuf(ClientboundSyncCarryDataPacket packet) {
        net.minecraft.network.FriendlyByteBuf buf = net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create();
        packet.encode(buf);
        return buf;
    }
}
