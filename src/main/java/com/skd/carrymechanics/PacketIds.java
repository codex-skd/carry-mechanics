package com.skd.carrymechanics;

import net.minecraft.resources.ResourceLocation;

public class PacketIds {
    public static final ResourceLocation START_RIDING = id("start_riding");
    public static final ResourceLocation SYNC_SCRIPTS = id("sync_scripts");
    public static final ResourceLocation START_RIDING_OTHER = id("start_riding_other");
    public static final ResourceLocation SYNC_CARRY_DATA = id("sync_carry_data");

    private static ResourceLocation id(String path) {
        return new ResourceLocation(CarryMechanics.MODID, path);
    }
}
