package com.skd.carrymechanics;

import net.minecraft.resources.Identifier;

public class PacketIds {
    public static final Identifier CHANNEL = Identifier.fromNamespaceAndPath(CarryMechanics.MODID, "main");

    public static final int START_RIDING = 0;
    public static final int SYNC_SCRIPTS = 1;
    public static final int START_RIDING_OTHER = 2;
    public static final int SYNC_CARRY_DATA = 3;
}
