package com.skd.carrymechanics.networking;

import com.skd.carrymechanics.PacketIds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

public class NetworkHelper {

    public static final SimpleChannel CHANNEL = ChannelBuilder.named(PacketIds.CHANNEL)
            .networkProtocolVersion(1)
            .simpleChannel();

    public static void registerPackets() {
        CHANNEL.messageBuilder(ClientboundStartRidingPacket.class)
                .encoder(ClientboundStartRidingPacket::encode)
                .decoder(ClientboundStartRidingPacket::decode)
                .consumerMainThread(ClientboundStartRidingPacket::handle)
                .add();

        CHANNEL.messageBuilder(ClientboundSyncScriptsPacket.class)
                .encoder(ClientboundSyncScriptsPacket::encode)
                .decoder(ClientboundSyncScriptsPacket::decode)
                .consumerMainThread(ClientboundSyncScriptsPacket::handle)
                .add();

        CHANNEL.messageBuilder(ClientboundStartRidingOtherPlayerPacket.class)
                .encoder(ClientboundStartRidingOtherPlayerPacket::encode)
                .decoder(ClientboundStartRidingOtherPlayerPacket::decode)
                .consumerMainThread(ClientboundStartRidingOtherPlayerPacket::handle)
                .add();

        CHANNEL.messageBuilder(ClientboundSyncCarryDataPacket.class)
                .encoder(ClientboundSyncCarryDataPacket::encode)
                .decoder(ClientboundSyncCarryDataPacket::decode)
                .consumerMainThread(ClientboundSyncCarryDataPacket::handle)
                .add();
    }

    public static void sendToPlayer(ServerPlayer player, Object packet) {
        CHANNEL.send(packet, PacketDistributor.PLAYER.with(player));
    }

    public static void sendToTrackingAndSelf(ServerPlayer player, Object packet) {
        CHANNEL.send(packet, PacketDistributor.TRACKING_ENTITY_AND_SELF.with(player));
    }

    public static void sendToAllPlayers(ServerLevel level, Object packet) {
        for (ServerPlayer player : level.players()) {
            sendToPlayer(player, packet);
        }
    }
}
