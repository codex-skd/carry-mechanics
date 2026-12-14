package com.skd.carrymechanics.client.keybinds;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;

public class CarryKeybinds {

    public static final KeyMapping CARRY_KEY = new KeyMapping(
            "key.carry_mechanics.carry",
            InputConstants.KEY_LSHIFT,
            KeyMapping.Category.MISC
    );

    /** Client-only: called from CarryMechanicsClient. */
    public static void register() {
        RegisterKeyMappingsEvent.BUS.addListener(CarryKeybinds::registerKeyMappings);
    }

    private static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(CARRY_KEY);
    }
}
