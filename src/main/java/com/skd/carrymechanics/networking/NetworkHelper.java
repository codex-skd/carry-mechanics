package com.skd.carrymechanics.networking;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Consumer;

public class NetworkHelper {

    public static void sendToAllPlayers(ServerLevel level, ResourceLocation id, Consumer<net.minecraft.network.FriendlyByteBuf> writer) {
        for (ServerPlayer player : level.players()) {
            ServerPlayNetworking.send(player, id, createBuf(writer));
        }
    }

    public static void sendToPlayer(ServerPlayer player, ResourceLocation id, Consumer<net.minecraft.network.FriendlyByteBuf> writer) {
        ServerPlayNetworking.send(player, id, createBuf(writer));
    }

    public static void sendToTrackingAndSelf(ServerPlayer player, ResourceLocation id, Consumer<net.minecraft.network.FriendlyByteBuf> writer) {
        net.minecraft.network.FriendlyByteBuf buf = createBuf(writer);
        ServerPlayNetworking.send(player, id, new net.minecraft.network.FriendlyByteBuf(buf.copy()));
        for (ServerPlayer tracking : net.fabricmc.fabric.api.networking.v1.PlayerLookup.tracking(player)) {
            ServerPlayNetworking.send(tracking, id, new net.minecraft.network.FriendlyByteBuf(buf.copy()));
        }
        buf.release();
    }

    private static net.minecraft.network.FriendlyByteBuf createBuf(Consumer<net.minecraft.network.FriendlyByteBuf> writer) {
        net.minecraft.network.FriendlyByteBuf buf = net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create();
        writer.accept(buf);
        return buf;
    }
}
