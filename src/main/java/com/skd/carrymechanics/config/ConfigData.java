package com.skd.carrymechanics.config;

import net.minecraftforge.common.ForgeConfigSpec;

import java.util.List;

public class ConfigData {
    public static ForgeConfigSpec.DoubleValue COMMON_MAX_DISTANCE;
    public static ForgeConfigSpec.DoubleValue COMMON_MAX_ENTITY_HEIGHT;
    public static ForgeConfigSpec.DoubleValue COMMON_MAX_ENTITY_WIDTH;
    public static ForgeConfigSpec.DoubleValue COMMON_BLOCK_SLOWNESS_MULTIPLIER;
    public static ForgeConfigSpec.DoubleValue COMMON_ENTITY_SLOWNESS_MULTIPLIER;
    public static ForgeConfigSpec.BooleanValue COMMON_HEAVY_TILES;
    public static ForgeConfigSpec.BooleanValue COMMON_HEAVY_ENTITIES;
    public static ForgeConfigSpec.BooleanValue COMMON_PICKUP_ALL_BLOCKS;
    public static ForgeConfigSpec.BooleanValue COMMON_PICKUP_HOSTILE_MOBS;
    public static ForgeConfigSpec.BooleanValue COMMON_SLOWNESS_IN_CREATIVE;
    public static ForgeConfigSpec.BooleanValue COMMON_ALLOW_BABIES;
    public static ForgeConfigSpec.BooleanValue COMMON_STACKABLE_ENTITIES;
    public static ForgeConfigSpec.IntValue COMMON_MAX_ENTITY_STACK_LIMIT;
    public static ForgeConfigSpec.BooleanValue COMMON_HIT_WHILE_CARRYING;
    public static ForgeConfigSpec.BooleanValue COMMON_DROP_CARRIED_WHEN_HIT;
    public static ForgeConfigSpec.BooleanValue COMMON_PICKUP_UNBREAKABLE_BLOCKS;
    public static ForgeConfigSpec.BooleanValue COMMON_USE_SCRIPTS;
    public static ForgeConfigSpec.BooleanValue COMMON_ENTITY_SIZE_MATTERS_STACKING;
    public static ForgeConfigSpec.BooleanValue COMMON_USE_WHITELIST_BLOCKS;
    public static ForgeConfigSpec.BooleanValue COMMON_USE_WHITELIST_ENTITIES;
    public static ForgeConfigSpec.BooleanValue COMMON_USE_WHITELIST_STACKING;
    public static ForgeConfigSpec.BooleanValue COMMON_ALLOW_TWO_TALL_BLOCKS;
    public static ForgeConfigSpec.BooleanValue COMMON_ALLOW_LARGE_BLOCKS;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> COMMON_ALLOWED_BLOCKS;
    public static ForgeConfigSpec.ConfigValue<List<? extends String>> COMMON_BLOCKED_BLOCKS;
    public static ForgeConfigSpec.BooleanValue CLIENT_RENDER_ARMS;
    public static ForgeConfigSpec.BooleanValue CLIENT_RENDER_NAME_TAG;
}
