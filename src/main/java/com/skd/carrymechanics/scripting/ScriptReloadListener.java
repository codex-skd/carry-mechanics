package com.skd.carrymechanics.scripting;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import com.skd.carrymechanics.CarryMechanics;
import com.skd.carrymechanics.networking.ClientboundSyncScriptsPacket;
import com.skd.carrymechanics.networking.NetworkHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.OnDatapackSyncEvent;

import java.util.ArrayList;
import java.util.Optional;

public class ScriptReloadListener implements ResourceManagerReloadListener {
    public static final ScriptReloadListener INSTANCE = new ScriptReloadListener();

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(ScriptReloadListener::onDatapackSync);
    }

    private static void onDatapackSync(OnDatapackSyncEvent event) {
        if (event.getPlayer() != null) {
            syncToClient(event.getPlayer());
        } else {
            event.getPlayerList().getPlayers().forEach(ScriptReloadListener::syncToClient);
        }
    }

    @Override
    public void onResourceManagerReload(ResourceManager manager) {
        var scripts = new ArrayList<CarryScript>();
        var converter = FileToIdConverter.json("scripts");

        converter.listMatchingResources(manager).forEach((id, resource) -> {
            try (var reader = resource.openAsReader()) {
                var element = JsonParser.parseReader(reader);
                CarryScript script = CarryScript.CODEC.parse(JsonOps.INSTANCE, element)
                        .getOrThrow(msg -> new RuntimeException("Script parse: " + msg));
                scripts.add(script);
            } catch (Exception e) {
                CarryMechanics.LOGGER.error("Failed to load script {}: {}", id, e.getMessage());
            }
        });

        ScriptManager.setScripts(scripts);
        CarryMechanics.LOGGER.info("Loaded {} carry scripts.", scripts.size());
    }

    public static void syncToClient(ServerPlayer player) {
        Tag serialized = CarryScript.CODEC.listOf()
                .encodeStart(NbtOps.INSTANCE, ScriptManager.SCRIPTS)
                .result().orElse(new ListTag());
        CompoundTag wrapper = new CompoundTag();
        if (serialized instanceof ListTag list) {
            wrapper.put("scripts", list);
        }
        NetworkHelper.sendToPlayer(player, new ClientboundSyncScriptsPacket(Optional.of(wrapper)));
    }

    public static void syncToAll(net.minecraft.server.MinecraftServer server) {
        Tag serialized = CarryScript.CODEC.listOf()
                .encodeStart(NbtOps.INSTANCE, ScriptManager.SCRIPTS)
                .result().orElse(new ListTag());
        CompoundTag wrapper = new CompoundTag();
        if (serialized instanceof ListTag list) {
            wrapper.put("scripts", list);
        }
        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            NetworkHelper.sendToPlayer(p, new ClientboundSyncScriptsPacket(Optional.of(wrapper)));
        }
    }
}
