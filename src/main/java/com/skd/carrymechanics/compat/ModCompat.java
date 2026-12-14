package com.skd.carrymechanics.compat;

import net.minecraftforge.fml.ModList;

public class ModCompat {

    public static boolean isModLoaded(String modid) {
        return ModList.get().isLoaded(modid);
    }
}
